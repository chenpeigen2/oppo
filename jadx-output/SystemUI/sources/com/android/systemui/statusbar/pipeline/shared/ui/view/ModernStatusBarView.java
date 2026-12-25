package com.android.systemui.statusbar.pipeline.shared.ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.R;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.BaseStatusBarFrameLayout;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.phone.OplusSysIconVisStateApplier;
import com.android.systemui.statusbar.phone.VisStateIcon;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.ModernStatusBarViewBinding;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ModernStatusBarView extends BaseStatusBarFrameLayout implements VisStateIcon {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ModernStatusBarView";
    public float appearAmount;
    public ModernStatusBarViewBinding binding;
    public int contrastTint;
    public int iconVisibleState;
    public boolean isStaticColor;
    public int lastAppliedTint;
    public int lastDispatcherTint;
    public int layoutLeft;
    private final Lazy oplusVisStateApplier$delegate;
    public String slot;
    public int tint;
    private final ArrayList<Rect> tmpRectList;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public ModernStatusBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 4, 0);
        this.tmpRectList = new ArrayList<>();
        this.layoutLeft = -1;
        this.iconVisibleState = 2;
        ModernStatusBarView$$ExternalSyntheticLambda0 modernStatusBarView$$ExternalSyntheticLambda0 = new ModernStatusBarView$$ExternalSyntheticLambda0();
        modernStatusBarView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusVisStateApplier$delegate = LazyKt__LazyJVMKt.lazy(modernStatusBarView$$ExternalSyntheticLambda0);
        this.appearAmount = 1.0f;
    }

    private static /* synthetic */ void getIconVisibleState$annotations() {
    }

    private final OplusSysIconVisStateApplier getOplusVisStateApplier() {
        return (OplusSysIconVisStateApplier) this.oplusVisStateApplier$delegate.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (getAppearAmount() > 0.0f) {
            int iSave = canvas.save();
            try {
                canvas.scale(getAppearAmount(), getAppearAmount(), canvas.getWidth() / 2, canvas.getHeight() / 2);
                super.dispatchDraw(canvas);
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // com.android.systemui.statusbar.phone.VisStateIcon
    public float getAppearAmount() {
        return this.appearAmount;
    }

    public final ModernStatusBarViewBinding getBinding$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        ModernStatusBarViewBinding modernStatusBarViewBinding = this.binding;
        if (modernStatusBarViewBinding != null) {
            return modernStatusBarViewBinding;
        }
        return null;
    }

    @Override // android.view.View
    public void getDrawingRect(Rect rect) {
        super.getDrawingRect(rect);
        int translationX = (int) getTranslationX();
        int translationY = (int) getTranslationY();
        rect.left += translationX;
        rect.right += translationX;
        rect.top += translationY;
        rect.bottom += translationY;
    }

    public final int getLastAppliedTint() {
        return this.lastAppliedTint;
    }

    public final int getLastDispatcherTint() {
        return this.lastDispatcherTint;
    }

    @Override // com.android.systemui.statusbar.BaseStatusBarFrameLayout, com.android.systemui.statusbar.StatusIconDisplayable
    public String getSlot() {
        String str = this.slot;
        if (str == null) {
            return null;
        }
        return str;
    }

    @Override // com.android.systemui.statusbar.BaseStatusBarFrameLayout, com.android.systemui.statusbar.StatusIconDisplayable
    public /* bridge */ /* synthetic */ int getSlotTag() {
        return super.getSlotTag();
    }

    @Override // com.android.systemui.statusbar.BaseStatusBarFrameLayout, com.android.systemui.statusbar.StatusIconDisplayable
    public int getVisibleState() {
        return this.iconVisibleState;
    }

    public void initView(String str, Function0 function0) {
        this.slot = str;
        Context context = ((FrameLayout) this).mContext;
        String str2 = this.slot;
        if (str2 == null) {
            str2 = null;
        }
        StatusBarIconView statusBarIconView = new StatusBarIconView(context, str2, null, false);
        statusBarIconView.setId(R.id.status_bar_dot);
        statusBarIconView.setVisibleState(1);
        int dimensionPixelSize = ((FrameLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.status_bar_icon_size_sp);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
        layoutParams.gravity = 8388627;
        addView(statusBarIconView, layoutParams);
        setBinding$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core((ModernStatusBarViewBinding) function0.invoke());
    }

    @Override // com.android.systemui.statusbar.StatusIconDisplayable
    public final boolean isIconVisible() {
        return getBinding$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getShouldIconBeVisible();
    }

    @Override // com.android.systemui.plugins.DarkIconDispatcher.DarkReceiver
    public void onDarkChanged(ArrayList<Rect> arrayList, float f, int i) {
    }

    @Override // com.android.systemui.plugins.DarkIconDispatcher.DarkReceiver
    public void onDarkChangedWithContrast(ArrayList<Rect> arrayList, int i, int i2) {
        this.tmpRectList.clear();
        this.tmpRectList.addAll(arrayList);
        this.tint = i;
        this.contrastTint = i2;
        int tint = DarkIconDispatcher.getTint(arrayList, this, i);
        int inverseTint = DarkIconDispatcher.getInverseTint(arrayList, this, i2);
        boolean z = ((i == this.lastDispatcherTint && tint == this.lastAppliedTint) || i == tint) ? false : true;
        this.lastDispatcherTint = i;
        this.lastAppliedTint = tint;
        if (z) {
            String str = this.slot;
            if (str == null) {
                str = null;
            }
            String hexString = Integer.toHexString(i);
            String hexString2 = Integer.toHexString(tint);
            int size = arrayList.size();
            int width = getWidth();
            int height = getHeight();
            int i3 = this.layoutLeft;
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("onDarkChangedWithContrast slot=", str, " dispatcher=0x", hexString, " applied=0x");
            ConstraintWidget$$ExternalSyntheticOutline0.m(size, hexString2, " areas=", " w=", sbM);
            RectList$$ExternalSyntheticOutline0.m(width, height, " h=", " left=", sbM);
            sbM.append(i3);
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, sbM.toString(), null, 8);
        }
        getBinding$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().onIconTintChanged(tint, inverseTint);
        getBinding$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().onDecorTintChanged(tint);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int[] locationOnScreen;
        super.onLayout(z, i, i2, i3, i4);
        if (this.isStaticColor || (locationOnScreen = getLocationOnScreen()) == null) {
            return;
        }
        if (!(locationOnScreen.length == 0)) {
            int i5 = this.layoutLeft;
            int i6 = locationOnScreen[0];
            if (i5 != i6) {
                this.layoutLeft = i6;
                onDarkChangedWithContrast(new ArrayList<>(this.tmpRectList), this.tint, this.contrastTint);
            }
        }
    }

    @Override // com.android.systemui.statusbar.phone.VisStateIcon
    public void setAppearAmount(float f) {
        if (this.appearAmount == f) {
            return;
        }
        this.appearAmount = f;
        invalidate();
    }

    public final void setBinding$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(ModernStatusBarViewBinding modernStatusBarViewBinding) {
        this.binding = modernStatusBarViewBinding;
    }

    @Override // com.android.systemui.statusbar.BaseStatusBarFrameLayout, com.android.systemui.statusbar.StatusIconDisplayable
    public void setDecorColor(int i) {
        getBinding$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().onDecorTintChanged(i);
    }

    @Override // com.android.systemui.statusbar.StatusIconDisplayable
    public final void setStaticDrawableColor(int i, int i2) {
        this.isStaticColor = true;
        getBinding$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().onIconTintChanged(i, i2);
    }

    @Override // com.android.systemui.statusbar.StatusIconDisplayable
    public final void setVisibleState(int i, boolean z) {
        if (i != this.iconVisibleState) {
            this.iconVisibleState = i;
            boolean z2 = false;
            ModernStatusBarView$setVisibleState$visibleRunnable$1 modernStatusBarView$setVisibleState$visibleRunnable$1 = new ModernStatusBarView$setVisibleState$visibleRunnable$1(0);
            modernStatusBarView$setVisibleState$visibleRunnable$1.this$0 = this;
            VarHandle.storeStoreFence();
            ModernStatusBarView$setVisibleState$visibleRunnable$1 modernStatusBarView$setVisibleState$visibleRunnable$12 = new ModernStatusBarView$setVisibleState$visibleRunnable$1(1);
            modernStatusBarView$setVisibleState$visibleRunnable$12.this$0 = this;
            VarHandle.storeStoreFence();
            OplusSysIconVisStateApplier oplusVisStateApplier = getOplusVisStateApplier();
            boolean z3 = i == 0;
            if (z) {
                Object parent = getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view != null && view.isShown()) {
                    z2 = true;
                }
            }
            oplusVisStateApplier.setVisibleState(z3, z2, modernStatusBarView$setVisibleState$visibleRunnable$1, modernStatusBarView$setVisibleState$visibleRunnable$12);
        }
    }

    @Override // com.android.systemui.statusbar.BaseStatusBarFrameLayout, com.android.systemui.statusbar.StatusIconDisplayable
    public void setStaticDrawableColor(int i) {
    }

    @Override // com.android.systemui.statusbar.BaseStatusBarFrameLayout, com.android.systemui.statusbar.StatusIconDisplayable
    public /* bridge */ /* synthetic */ void setVisibleState(int i) {
        super.setVisibleState(i);
    }
}
