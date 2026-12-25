package com.oplus.systemui.plugins.qs.customize.view.viewholder;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewKt$$ExternalSyntheticBUOutline0;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.QSSpecialModeUpdateMonitor;
import com.oplus.systemui.plugins.qs.CellCalculatorManager;
import com.oplus.systemui.plugins.qs.customize.view.deformation.DeformationFrameLayout;
import com.oplus.systemui.plugins.qs.customize.view.deformation.ITileViewCreator;
import com.oplus.systemui.plugins.qs.customize.view.tile.QsLabelView;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel;
import com.oplus.systemui.plugins.qs.widget.OplusQsBrightnessVolumeLayout;
import com.oplus.systemui.plugins.qs.widget.OplusQsToggleSliderLayout;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.view.SmoothCornersGradientDrawable;
import com.oplusos.systemui.common.view.ViewExtKt;
import com.oplusos.systemui.common.viewholder.CellInfo;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class EditableBrightnessVolumeViewHolder extends BaseEditableViewHolder {
    public static final Companion Companion = new Companion();
    private static final SpanSize DEFAULT_SIZE = SpanCache.INSTANCE.spanSize(1, 2);
    private static final String TAG = "EditableBrightnessVolumeViewHolder";
    private final EditableBrightnessViewHolder brightnessViewHolder;
    private CharSequence contentDescription;
    public boolean isBeingDragged;
    public boolean isEditMode;
    public boolean isImmersiveOperation;
    public boolean isListening;
    public View strokeBgView;
    public final int strokeWidth;
    private final EditableVolumeViewHolder volumeViewHolder;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.view.viewholder.EditableBrightnessVolumeViewHolder$1, reason: invalid class name */
    public final class AnonymousClass1 implements ITileViewCreator {
        public /* synthetic */ Context $context;
        public /* synthetic */ EditableBrightnessVolumeViewHolder this$0;

        @Override // com.oplus.systemui.plugins.qs.customize.view.deformation.ITileViewCreator
        public final View fetchTileView(QsLabelView qsLabelView, SpanSize spanSize, boolean z) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.$context);
            EditableBrightnessVolumeViewHolder editableBrightnessVolumeViewHolder = this.this$0;
            View viewInflate = layoutInflaterFrom.inflate(R.layout.oplus_qs_brightness_volume_layout, (ViewGroup) editableBrightnessVolumeViewHolder.getDeformationContainer(), false);
            Context context = this.$context;
            if (viewInflate instanceof OplusQsBrightnessVolumeLayout) {
                CellCalculatorManager.LayoutConstraint layoutConstraint = CellCalculatorManager.Companion.getInstance(context).getLayoutConstraint(SpanCache.ONE_X_TWO, false, editableBrightnessVolumeViewHolder.isEditMode, false);
                OplusQsBrightnessVolumeLayout oplusQsBrightnessVolumeLayout = (OplusQsBrightnessVolumeLayout) viewInflate;
                View viewFindViewById = oplusQsBrightnessVolumeLayout.findViewById(R.id.view_bg_stroke);
                SmoothCornersGradientDrawable smoothCornersGradientDrawable = new SmoothCornersGradientDrawable();
                smoothCornersGradientDrawable.setStroke(editableBrightnessVolumeViewHolder.strokeWidth, context.getColor(R.color.qs_edit_personal_dark_color));
                viewFindViewById.setBackground(smoothCornersGradientDrawable);
                editableBrightnessVolumeViewHolder.strokeBgView = viewFindViewById;
                editableBrightnessVolumeViewHolder.contentDescription = context.getResources().getString(R.string.oplus_qs_move_brightness_volume);
                View view = editableBrightnessVolumeViewHolder.strokeBgView;
                if (view == null) {
                    view = null;
                }
                ViewExtKt.setTalkBackEnabled(view, false, editableBrightnessVolumeViewHolder.contentDescription);
                oplusQsBrightnessVolumeLayout.setImportantForAccessibility(2);
                OplusQsToggleSliderLayout oplusQsToggleSliderLayout = (OplusQsToggleSliderLayout) oplusQsBrightnessVolumeLayout.findViewById(R.id.brightness_slider);
                if (oplusQsToggleSliderLayout != null) {
                    ViewGroup.LayoutParams layoutParams = oplusQsToggleSliderLayout.getLayoutParams();
                    if (layoutParams == null) {
                        ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        return null;
                    }
                    layoutParams.width = layoutConstraint.getCapsuleWidth();
                    oplusQsToggleSliderLayout.setLayoutParams(layoutParams);
                }
                editableBrightnessVolumeViewHolder.brightnessViewHolder.initSliderLayout(oplusQsToggleSliderLayout);
                if (oplusQsToggleSliderLayout != null) {
                    EditableBrightnessVolumeViewHolder$1$$ExternalSyntheticLambda0 editableBrightnessVolumeViewHolder$1$$ExternalSyntheticLambda0 = new EditableBrightnessVolumeViewHolder$1$$ExternalSyntheticLambda0();
                    editableBrightnessVolumeViewHolder$1$$ExternalSyntheticLambda0.f$0 = editableBrightnessVolumeViewHolder;
                    editableBrightnessVolumeViewHolder$1$$ExternalSyntheticLambda0.f$1 = context;
                    editableBrightnessVolumeViewHolder$1$$ExternalSyntheticLambda0.f$2 = (OplusQsBrightnessVolumeLayout) viewInflate;
                    editableBrightnessVolumeViewHolder$1$$ExternalSyntheticLambda0.f$3 = layoutConstraint;
                    VarHandle.storeStoreFence();
                    oplusQsToggleSliderLayout.setOnRadiusUpdateListener(editableBrightnessVolumeViewHolder$1$$ExternalSyntheticLambda0);
                }
                OplusQsToggleSliderLayout oplusQsToggleSliderLayout2 = (OplusQsToggleSliderLayout) oplusQsBrightnessVolumeLayout.findViewById(R.id.qs_volume_slider_layout);
                if (oplusQsToggleSliderLayout2 != null) {
                    ViewGroup.LayoutParams layoutParams2 = oplusQsToggleSliderLayout2.getLayoutParams();
                    if (layoutParams2 == null) {
                        ViewKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        return null;
                    }
                    layoutParams2.width = layoutConstraint.getCapsuleWidth();
                    oplusQsToggleSliderLayout2.setLayoutParams(layoutParams2);
                }
                editableBrightnessVolumeViewHolder.volumeViewHolder.initSliderLayout(oplusQsToggleSliderLayout2);
            }
            return viewInflate;
        }

        @Override // com.oplus.systemui.plugins.qs.customize.view.deformation.ITileViewCreator
        public CellInfo getCellInfo() {
            return this.this$0.getCellInfo();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public EditableBrightnessVolumeViewHolder(Context context, ViewGroup viewGroup, TileEditViewModel tileEditViewModel) {
        super(context, viewGroup, tileEditViewModel);
        this.brightnessViewHolder = new EditableBrightnessViewHolder();
        this.volumeViewHolder = new EditableVolumeViewHolder(context);
        this.strokeWidth = context.getResources().getDimensionPixelSize(R.dimen.qs_edit_personal_stroke_width);
        DeformationFrameLayout deformationContainer = getDeformationContainer();
        SpanSize spanSize = DEFAULT_SIZE;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$context = context;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        DeformationFrameLayout.init$default(deformationContainer, spanSize, anonymousClass1, null, false, 12);
        DeformationFrameLayout deformationContainer2 = getDeformationContainer();
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        deformationContainer2.setElevation(20.0f);
        this.isListening = super.isListening;
        this.isEditMode = super.isEditMode;
        this.isBeingDragged = super.isBeingDragged;
        this.isImmersiveOperation = super.isImmersiveOperation;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.viewholder.BaseEditableViewHolder
    public final boolean isEditMode() {
        return this.isEditMode;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.viewholder.BaseEditableViewHolder
    public final boolean isImmersiveOperation() {
        return this.isImmersiveOperation;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.viewholder.BaseEditableViewHolder, com.oplusos.systemui.common.viewholder.BaseViewHolder
    public final void onViewCreated() {
        super.onViewCreated();
        getDeformationContainer().setDefaultPressFeedbackHandler(null);
        DeformationFrameLayout deformationContainer = getDeformationContainer();
        deformationContainer.setImportantForAccessibility(2);
        deformationContainer.setContentDescription(null);
        deformationContainer.setRemoveIconContentDescription(deformationContainer.getContext().getResources().getString(R.string.oplus_qs_remove_brightness_volume));
        this.brightnessViewHolder.onViewCreated();
        this.volumeViewHolder.onViewCreated();
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.viewholder.BaseEditableViewHolder
    public void setBeingDragged(boolean z) {
        if (this.isBeingDragged != z) {
            this.isBeingDragged = z;
            super.setBeingDragged(z);
            this.brightnessViewHolder.setBeingDragged(z);
            this.volumeViewHolder.setBeingDragged(z);
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.viewholder.BaseEditableViewHolder
    public void setEditMode(boolean z) {
        if (this.isEditMode != z) {
            this.isEditMode = z;
            super.setEditMode(z);
            View view = this.strokeBgView;
            if (view == null) {
                view = null;
            }
            view.setVisibility(z ? 0 : 8);
            this.brightnessViewHolder.setEditMode(z);
            this.volumeViewHolder.setEditMode(z);
            View view2 = this.strokeBgView;
            if (view2 == null) {
                view2 = null;
            }
            CharSequence contentDescription = view2.getContentDescription();
            if (contentDescription != null) {
                this.contentDescription = contentDescription;
            }
            View view3 = this.strokeBgView;
            ViewExtKt.setTalkBackEnabled(view3 != null ? view3 : null, z, this.contentDescription);
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.viewholder.BaseEditableViewHolder
    public void setImmersiveOperation(boolean z) {
        if (this.isImmersiveOperation != z) {
            this.isImmersiveOperation = z;
            super.setImmersiveOperation(z);
            View view = this.strokeBgView;
            if (view == null) {
                view = null;
            }
            view.setVisibility(!z && this.isEditMode ? 0 : 8);
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.viewholder.BaseEditableViewHolder
    public void setListening(boolean z) {
        if (this.isListening != z) {
            this.isListening = z;
            this.brightnessViewHolder.setListening(z);
            this.volumeViewHolder.setListening(z);
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.viewholder.BaseEditableViewHolder
    public void updateColor(QSSpecialModeUpdateMonitor.ColorType colorType) {
        GradientDrawable gradientDrawable;
        this.brightnessViewHolder.updateColor(colorType);
        this.volumeViewHolder.updateColor(colorType);
        if (colorType == QSSpecialModeUpdateMonitor.ColorType.UI_MODE) {
            boolean zIsNeedDarkThemeColor = QsColorUtil.isNeedDarkThemeColor(getContext(), false);
            View view = this.strokeBgView;
            int i = this.strokeWidth;
            if (zIsNeedDarkThemeColor) {
                if (view == null) {
                    view = null;
                }
                Drawable background = view.getBackground();
                gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
                if (gradientDrawable != null) {
                    gradientDrawable.setStroke(i, getContext().getResources().getColor(R.color.qs_edit_personal_dark_color));
                    return;
                }
                return;
            }
            if (view == null) {
                view = null;
            }
            Drawable background2 = view.getBackground();
            gradientDrawable = background2 instanceof GradientDrawable ? (GradientDrawable) background2 : null;
            if (gradientDrawable != null) {
                gradientDrawable.setStroke(i, getContext().getResources().getColor(R.color.qs_edit_personal_color));
            }
        }
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.viewholder.BaseEditableViewHolder
    public void updateDrawable(List<SpanSize> list, boolean z) {
        if (list.contains(SpanCache.TWO_X_TWO)) {
            EditableBrightnessViewHolder editableBrightnessViewHolder = this.brightnessViewHolder;
            QSSpecialModeUpdateMonitor.ColorType colorType = QSSpecialModeUpdateMonitor.ColorType.UI_MODE;
            editableBrightnessViewHolder.updateColor(colorType);
            this.volumeViewHolder.updateColor(colorType);
        }
    }
}
