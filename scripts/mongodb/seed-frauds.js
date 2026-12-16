//Sample fraud records for local development and testing only.

const database = db;

database.frauds.updateOne(
    { customerId: NumberLong("1001") },
    {
        $setOnInsert: {
            customerId: NumberLong("1001"),
            isFraudster: true,
            createdDate: new Date(),
            lastModifiedDate: new Date()
        }
    },
    { upsert: true }
);

database.frauds.updateOne(
    { customerId: NumberLong("1002") },
    {
        $setOnInsert: {
            customerId: NumberLong("1002"),
            isFraudster: false,
            createdDate: new Date(),
            lastModifiedDate: new Date()
        }
    },
    { upsert: true }
);

print("Fraud sample data initialization completed.");

