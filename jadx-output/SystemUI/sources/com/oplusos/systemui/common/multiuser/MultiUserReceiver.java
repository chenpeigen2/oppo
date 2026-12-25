package com.oplusos.systemui.common.multiuser;

import com.oplusos.systemui.common.receiver.AbstractReceiver;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MultiUserReceiver extends AbstractReceiver {
    public static final Companion Companion = new Companion();
    private static volatile MultiUserReceiver sInstance;
    private final MultiUserReceiver$mMultiUserReceiverListener$1 mMultiUserReceiverListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final MultiUserReceiver getInstance() {
            if (MultiUserReceiver.sInstance == null) {
                synchronized (MultiUserReceiver.class) {
                    if (MultiUserReceiver.sInstance == null) {
                        MultiUserReceiver.sInstance = new MultiUserReceiver();
                    }
                }
            }
            MultiUserReceiver multiUserReceiver = MultiUserReceiver.sInstance;
            multiUserReceiver.getClass();
            return multiUserReceiver;
        }
    }

    public MultiUserReceiver() {
        MultiUserReceiver$mMultiUserReceiverListener$1 multiUserReceiver$mMultiUserReceiverListener$1 = new MultiUserReceiver$mMultiUserReceiverListener$1();
        multiUserReceiver$mMultiUserReceiverListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMultiUserReceiverListener = multiUserReceiver$mMultiUserReceiverListener$1;
        addListener(multiUserReceiver$mMultiUserReceiverListener$1);
    }

    public static final MultiUserReceiver getInstance() {
        return Companion.getInstance();
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public String[] getActions() {
        return new String[]{"android.intent.action.USER_ADDED", "android.intent.action.USER_SWITCHED", "android.intent.action.USER_UNLOCKED", "android.intent.action.USER_PRESENT"};
    }
}
