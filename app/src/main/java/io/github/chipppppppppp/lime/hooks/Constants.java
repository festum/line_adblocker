package io.github.chipppppppppp.lime.hooks;

public class Constants {
    public static final String PACKAGE_NAME = "jp.naver.line.android";
    public static final String MODULE_NAME = "io.github.chipppppppppp.lime";

    public static class HookTarget {
        public String className;
        public String methodName;

        public HookTarget(String className, String methodName) {
            this.className = className;
            this.methodName = methodName;
        }
    }

    // Hook targets for LINE 26.20.0 (versionCode 262000117).
    // Obfuscated names change on every LINE release; re-locate them with jadx when updating.

    // jj8.d#i(Context): builder producing "ANDROIDSECONDARY\t<ver>\tAndroid OS\t<os>"
    static final HookTarget USER_AGENT_HOOK = new HookTarget("jj8.d", "i");
    // oy2.t0: WebViewClientCompat used by the in-app browser (holds IabWebViewCallbackImpl)
    static final HookTarget WEBVIEW_CLIENT_HOOK = new HookTarget("oy2.t0", "onPageFinished");
    // gk8.n1#a(bh8.b metadata, ke8.g muteType): writes the mute flag into outgoing message metadata
    static final HookTarget MUTE_MESSAGE_HOOK = new HookTarget("gk8.n1", "a");
    // MARK_AS_READ_HOOK removed: na3.e$d#run no longer exists in 26.x.
    // PreventMarkAsRead uses REQUEST_HOOK instead.
    // MainChatDataManager$getUnarchivedChatDataListOrderedByLastMessage$2#invokeSuspend
    static final HookTarget ARCHIVE_HOOK = new HookTarget("am3.a1", "invokeSuspend");
    // gk8.s#b(int, Continuation): receive-operation handler for NOTIFIED_READ_MESSAGE
    static final HookTarget NOTIFICATION_READ_HOOK = new HookTarget("gk8.s", "b");
    // org.apache.thrift.n: abstract TServiceClient base; c = sendBase(name, args), b = receiveBase(name, result)
    static final HookTarget REQUEST_HOOK = new HookTarget("org.apache.thrift.n", "c");
    static final HookTarget RESPONSE_HOOK = new HookTarget("org.apache.thrift.n", "b");

    // Non-obfuscated classes that moved packages between releases
    static final String IN_APP_BROWSER_ACTIVITY = "com.linecorp.line.iab.browser.impl.InAppBrowserActivity";
    static final String WELCOME_FRAGMENT = "com.linecorp.line.registration.ui.fragment.WelcomeFragment";
}
