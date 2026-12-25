package com.oplus.systemui.plugins.qs.customize.view.animation.drag.helper;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.ItemDragCallBack;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class RecyclerViewDragHelper$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ItemDragCallBack f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ RecyclerViewDragHelper f$2;
    public /* synthetic */ RecyclerView.ViewHolder f$3;

    public /* synthetic */ RecyclerViewDragHelper$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ItemDragCallBack itemDragCallBack = this.f$0;
                Object obj = this.f$1;
                return RecyclerViewDragHelper.m10380$r8$lambda$6avmqme2alIqWlHx6afW63fhJs(this.f$3, itemDragCallBack, this.f$2, obj);
            default:
                RecyclerViewDragHelper recyclerViewDragHelper = this.f$2;
                Object obj2 = this.f$1;
                return RecyclerViewDragHelper.$r8$lambda$W7IPzKo1xn5mTsMOj2d6W87ivMQ(this.f$3, this.f$0, recyclerViewDragHelper, obj2);
        }
    }
}
