package com.oplus.systemui.plugins.qs.customize.view.viewholder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor;
import com.oplus.systemui.plugins.qs.customize.view.deformation.DeformationFrameLayout;
import com.oplus.systemui.plugins.qs.customize.view.deformation.ITileViewCreator;
import com.oplus.systemui.plugins.qs.customize.view.tile.QsLabelView;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.viewholder.CellInfo;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class EmptyViewHolder extends BaseEditableViewHolder {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.viewholder.EmptyViewHolder$1, reason: invalid class name */
    public final class AnonymousClass1 implements ITileViewCreator {
        public /* synthetic */ Context $context;
        public /* synthetic */ Function1 $onClick;
        public /* synthetic */ EmptyViewHolder this$0;

        @Override // com.oplus.systemui.plugins.qs.customize.view.deformation.ITileViewCreator
        public final View fetchTileView(QsLabelView qsLabelView, SpanSize spanSize, boolean z) {
            View view = new View(this.$context);
            Context context = this.$context;
            EmptyViewHolder emptyViewHolder = this.this$0;
            Function1 function1 = this.$onClick;
            view.setBackgroundColor(0);
            view.setImportantForAccessibility(1);
            view.setContentDescription(context.getString(R.string.oplus_qs_edit_add_tile));
            EmptyViewHolder$1$fetchTileView$1$1 emptyViewHolder$1$fetchTileView$1$1 = new EmptyViewHolder$1$fetchTileView$1$1();
            emptyViewHolder$1$fetchTileView$1$1.this$0 = emptyViewHolder;
            emptyViewHolder$1$fetchTileView$1$1.$onClick = function1;
            VarHandle.storeStoreFence();
            view.setOnClickListener(emptyViewHolder$1$fetchTileView$1$1);
            return view;
        }

        @Override // com.oplus.systemui.plugins.qs.customize.view.deformation.ITileViewCreator
        public CellInfo getCellInfo() {
            return this.this$0.getCellInfo();
        }
    }

    public EmptyViewHolder(Context context, ViewGroup viewGroup, boolean z, Function1 function1) {
        super(context, viewGroup, null);
        DeformationFrameLayout deformationContainer = getDeformationContainer();
        SpanSize spanSize = SpanCache.INSTANCE.spanSize(1, 1);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$context = context;
        anonymousClass1.this$0 = this;
        anonymousClass1.$onClick = function1;
        VarHandle.storeStoreFence();
        DeformationFrameLayout.init$default(deformationContainer, spanSize, anonymousClass1, null, z, 4);
        setPersonalArea(z);
        setEditMode(true);
        setImmersiveOperation(true);
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.viewholder.BaseEditableViewHolder
    public void updateColor(QSSpecialModeUpdateMonitor.ColorType colorType) {
    }
}
