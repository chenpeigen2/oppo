package com.oplus.systemui.common.receiver;

import com.oplusos.systemui.common.receiver.AbstractReceiver;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SystemDialogReceiver extends AbstractReceiver {
    public static final String EXTRA_REASON = "reason";
    public static final String REASON_ASSIST = "assist";
    public static final String REASON_CALL = "call";
    public static final String REASON_HOME_KEY = "homekey";
    public static final String REASON_RECENT_APPS = "recentapps";
    public static final String REASON_VOICEINTERACTION = "voiceinteraction";
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(new SystemDialogReceiver$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getInstance$annotations() {
        }

        public final SystemDialogReceiver getInstance() {
            return (SystemDialogReceiver) SystemDialogReceiver.instance$delegate.getValue();
        }
    }

    public static final SystemDialogReceiver getInstance() {
        return Companion.getInstance();
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public String[] getActions() {
        return new String[]{"android.intent.action.CLOSE_SYSTEM_DIALOGS"};
    }
}
