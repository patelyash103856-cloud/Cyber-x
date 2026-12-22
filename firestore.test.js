const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_cyberx";
const BOB_UID = "bob_cyberx";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) await testEnv.cleanup();
});

beforeEach(async () => {
  if (testEnv) await testEnv.clearFirestore();
});

test("Unauthenticated users cannot read or write any CYBER X docs", async () => {
  const db = testEnv.unauthenticatedContext().firestore();
  await assertFails(db.collection("users").doc(ALICE_UID).get());
  await assertFails(
    db.collection("users").doc(ALICE_UID).collection("feedback").doc("f1").set({
      userId: ALICE_UID,
      rating: 5,
      appVersion: "1.0",
      createdAt: new Date(Date.now() - 1000),
    })
  );
});

test("Owner can create & update their profile, reject cross-user & ghost fields", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const now = new Date(Date.now() - 2000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alice",
      preferredLang: "en",
      totalScore: 0,
      questsCompleted: 0,
      privacyScore: 0,
      createdAt: now,
      updatedAt: now,
    })
  );

  // Partial update allowed fields
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      preferredLang: "hi",
      privacyScore: 50,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Ghost field blocked
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 400),
    })
  );

  // Cross-user read & write blocked
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).update({
      privacyScore: 100,
      updatedAt: new Date(Date.now() - 300),
    })
  );
});

test("Quest progress create, update & list isolation", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const now = new Date(Date.now() - 2000);

  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("questProgress")
      .doc("BASIC_1")
      .set({
        userId: ALICE_UID,
        level: "BASIC",
        stage: 1,
        bestScore: 3,
        attempts: 1,
        createdAt: now,
        updatedAt: now,
      })
  );

  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("questProgress")
      .doc("BASIC_1")
      .update({
        bestScore: 3,
        attempts: 2,
        updatedAt: new Date(Date.now() - 500),
      })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("questProgress").get()
  );

  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("questProgress").get()
  );
});

test("Feedback allows create with optional message and blocks updates or invalid ratings", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const now = new Date(Date.now() - 1000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("feedback").doc("fb_1").set({
      userId: ALICE_UID,
      rating: 5,
      message: "Amazing cyber safety app!",
      appVersion: "1.0",
      createdAt: now,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("feedback").doc("fb_2").set({
      userId: ALICE_UID,
      rating: 4,
      appVersion: "1.0",
      createdAt: now,
    })
  );

  // Invalid rating > 5 rejected
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("feedback").doc("fb_3").set({
      userId: ALICE_UID,
      rating: 6,
      appVersion: "1.0",
      createdAt: now,
    })
  );

  // Update forbidden
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("feedback").doc("fb_1").update({
      rating: 1,
    })
  );
});

test("Notifications allow owner read & read-flag toggle only", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const now = new Date(Date.now() - 1000);

  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("notifications")
      .doc("welcome_cyberx")
      .set({
        userId: ALICE_UID,
        title: "Welcome to CYBER X",
        body: "Stay safe online!",
        category: "SYSTEM",
        read: false,
        createdAt: now,
      })
  );

  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("notifications")
      .doc("welcome_cyberx")
      .update({ read: true })
  );

  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("notifications")
      .doc("welcome_cyberx")
      .update({ title: "Tampered" })
  );
});
