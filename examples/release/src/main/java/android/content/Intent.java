package android.content;

// Stub of the Android class, so the companion extension compiles on the JVM.
public class Intent {
    public static final String ACTION_SEND = "android.intent.action.SEND";
    public static final String EXTRA_TEXT = "android.intent.extra.TEXT";
    private final String action;
    private String type;
    private String text;

    public Intent(String action) { this.action = action; }

    public Intent setType(String type) { this.type = type; return this; }

    public Intent putExtra(String name, String value) { this.text = value; return this; }

    @Override
    public String toString() { return "Intent(" + action + ", " + type + ", " + text + ")"; }
}
