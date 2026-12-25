package com.android.systemui.qs.tiles.dialog;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.widget.ImageView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InternetDetailsContentManager$updateMobileUI$1 implements Runnable {
    public /* synthetic */ InternetDetailsContentManager this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.dialog.InternetDetailsContentManager$updateMobileUI$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Drawable $drawable;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ImageView imageView = ((InternetDetailsContentManager) this.this$0).signalIcon;
                    if (imageView == null) {
                        imageView = null;
                    }
                    imageView.setImageDrawable(this.$drawable);
                    break;
                default:
                    ((ImageView) this.this$0).setImageDrawable(this.$drawable);
                    break;
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        InternetDetailsContentManager internetDetailsContentManager = this.this$0;
        Drawable drawableAccess$getSignalStrengthDrawable = InternetDetailsContentManager.access$getSignalStrengthDrawable(internetDetailsContentManager, internetDetailsContentManager.defaultDataSubId);
        Handler handler = this.this$0.handler;
        InternetDetailsContentManager internetDetailsContentManager2 = this.this$0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = internetDetailsContentManager2;
        anonymousClass1.$drawable = drawableAccess$getSignalStrengthDrawable;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }
}
