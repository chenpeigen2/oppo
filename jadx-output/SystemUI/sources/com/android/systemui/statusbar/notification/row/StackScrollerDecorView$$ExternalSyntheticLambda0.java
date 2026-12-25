package com.android.systemui.statusbar.notification.row;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class StackScrollerDecorView$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StackScrollerDecorView f$0;
    public /* synthetic */ Consumer f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                StackScrollerDecorView stackScrollerDecorView = this.f$0;
                Consumer consumer = this.f$1;
                Boolean bool = (Boolean) obj;
                int i = StackScrollerDecorView.$r8$clinit;
                stackScrollerDecorView.onContentVisibilityAnimationEnd();
                if (consumer != null) {
                    consumer.accept(bool);
                    break;
                }
                break;
            default:
                StackScrollerDecorView stackScrollerDecorView2 = this.f$0;
                Consumer consumer2 = this.f$1;
                Boolean bool2 = (Boolean) obj;
                int i2 = StackScrollerDecorView.$r8$clinit;
                stackScrollerDecorView2.onContentVisibilityAnimationEnd();
                if (consumer2 != null) {
                    consumer2.accept(bool2);
                    break;
                }
                break;
        }
    }
}
