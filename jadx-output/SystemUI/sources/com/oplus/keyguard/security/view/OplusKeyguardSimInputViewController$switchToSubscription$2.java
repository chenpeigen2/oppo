package com.oplus.keyguard.security.view;

import android.app.PendingIntent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardSimInputViewController$switchToSubscription$2 implements Runnable {
    public /* synthetic */ PendingIntent $callbackIntent;
    public /* synthetic */ int $lockedSlotId;
    public /* synthetic */ int $lockedSubId;
    public /* synthetic */ OplusKeyguardSimInputViewController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$switchToSubscription$2$4, reason: invalid class name */
    public final class AnonymousClass4 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusKeyguardSimInputViewController this$0;

        public /* synthetic */ AnonymousClass4(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ((OplusKeyguardSimInputView) this.this$0.mView).showAlertDialog();
                    break;
                default:
                    ((OplusKeyguardSimInputView) this.this$0.mView).showAlertDialog();
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$switchToSubscription$2.run():void");
    }
}
