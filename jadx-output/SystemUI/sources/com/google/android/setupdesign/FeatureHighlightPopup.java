package com.google.android.setupdesign;

import android.content.Context;
import android.view.View;
import android.widget.PopupWindow;
import com.google.android.setupdesign.view.ToolTipOverlayView;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FeatureHighlightPopup {
    private final View anchor;
    public final boolean clippingEnabled;
    private final Function0 dismissCallback;
    private PopupWindow popUpWindow;
    private final String primaryButtonText;
    private final String primaryText;
    private final String secondaryText;

    public static void $r8$lambda$1r6zY1OxUrfzcE_7_DuoUYHaTw8(FeatureHighlightPopup featureHighlightPopup) {
        featureHighlightPopup.popUpWindow = null;
        featureHighlightPopup.dismissCallback.invoke();
    }

    public static Unit $r8$lambda$KImcIoy5Ow9sc9ZdR3yidVKAb1I(FeatureHighlightPopup featureHighlightPopup) {
        PopupWindow popupWindow = featureHighlightPopup.popUpWindow;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        return Unit.INSTANCE;
    }

    public FeatureHighlightPopup(View view, boolean z, String str, String str2, String str3, Function0 function0) {
        this.anchor = view;
        this.clippingEnabled = z;
        this.primaryText = str;
        this.secondaryText = str2;
        this.primaryButtonText = str3;
        this.dismissCallback = function0;
    }

    public final void dismissWithoutCallback() {
        PopupWindow popupWindow = this.popUpWindow;
        if (popupWindow != null) {
            FeatureHighlightPopup$$ExternalSyntheticLambda0 featureHighlightPopup$$ExternalSyntheticLambda0 = new FeatureHighlightPopup$$ExternalSyntheticLambda0(0);
            featureHighlightPopup$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            popupWindow.setOnDismissListener(featureHighlightPopup$$ExternalSyntheticLambda0);
        }
        PopupWindow popupWindow2 = this.popUpWindow;
        if (popupWindow2 != null) {
            popupWindow2.dismiss();
        }
    }

    public final boolean isToolTipVisible() {
        PopupWindow popupWindow = this.popUpWindow;
        if (popupWindow != null) {
            return popupWindow.isShowing();
        }
        return false;
    }

    public final void showPopup() {
        Context context = this.anchor.getContext();
        this.popUpWindow = new PopupWindow(-1, -1);
        context.getClass();
        ToolTipOverlayView toolTipOverlayView = new ToolTipOverlayView(context, null, 6, 0);
        toolTipOverlayView.setAnchorView(this.anchor);
        FeatureHighlightPopup$$ExternalSyntheticLambda1 featureHighlightPopup$$ExternalSyntheticLambda1 = new FeatureHighlightPopup$$ExternalSyntheticLambda1();
        featureHighlightPopup$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        toolTipOverlayView.setOnDismissRequested(featureHighlightPopup$$ExternalSyntheticLambda1);
        String str = this.primaryText;
        if (str != null) {
            toolTipOverlayView.setPrimaryText(str);
        }
        String str2 = this.secondaryText;
        if (str2 != null) {
            toolTipOverlayView.setSecondaryText(str2);
        }
        String str3 = this.primaryButtonText;
        if (str3 != null) {
            toolTipOverlayView.setPrimaryButtonText(str3);
        }
        PopupWindow popupWindow = this.popUpWindow;
        if (popupWindow != null) {
            popupWindow.setContentView(toolTipOverlayView);
            popupWindow.setFocusable(true);
            popupWindow.setClippingEnabled(this.clippingEnabled);
            FeatureHighlightPopup$$ExternalSyntheticLambda0 featureHighlightPopup$$ExternalSyntheticLambda0 = new FeatureHighlightPopup$$ExternalSyntheticLambda0(1);
            featureHighlightPopup$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            popupWindow.setOnDismissListener(featureHighlightPopup$$ExternalSyntheticLambda0);
        }
        PopupWindow popupWindow2 = this.popUpWindow;
        if (popupWindow2 != null) {
            popupWindow2.showAtLocation(this.anchor, 0, 0, 0);
        }
    }
}
