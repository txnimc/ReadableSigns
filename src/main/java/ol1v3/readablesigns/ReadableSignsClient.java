package ol1v3.readablesigns;


/** Client-only setup, called by each loader's client entry after {@link ReadableSigns#init}. Never runs on a dedicated server. */
public final class ReadableSignsClient {
    private ReadableSignsClient() {
    }

    public static void init() {
        ReadableSigns.LOG.info("{} client ready", ReadableSigns.NAME);
    }
}
