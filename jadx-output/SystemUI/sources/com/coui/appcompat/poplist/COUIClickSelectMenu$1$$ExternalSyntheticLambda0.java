package com.coui.appcompat.poplist;

import android.content.res.Resources;
import android.view.View;
import com.coui.appcompat.poplist.COUIClickSelectMenu;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUIClickSelectMenu$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ COUIClickSelectMenu.AnonymousClass1 f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ int f$3;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        COUIClickSelectMenu.AnonymousClass1 anonymousClass1 = this.f$0;
        View view = this.f$1;
        int i = this.f$2;
        int i2 = this.f$3;
        COUIClickSelectMenu cOUIClickSelectMenu = anonymousClass1.this$0;
        if (cOUIClickSelectMenu.mEnable) {
            cOUIClickSelectMenu.mPopup.show(i, i2, view, false);
        }
    }
}
