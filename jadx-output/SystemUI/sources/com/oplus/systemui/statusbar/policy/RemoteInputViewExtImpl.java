package com.oplus.systemui.statusbar.policy;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.ViewRootImpl;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.window.OnBackInvokedCallback;
import android.window.WindowOnBackInvokedDispatcher;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.policy.RemoteInputView;
import com.android.systemui.statusbar.policy.RemoteInputViewExt;
import com.oplus.systemui.notification.extend.OplusNotificationEx;
import com.oplus.systemui.notification.row.material.MaterialColorMode;
import com.oplus.systemui.notification.row.material.NotificationColorPalette;
import com.oplus.systemui.notification.row.material.NotificationMaterialColorEx;
import com.oplus.systemui.notification.utlils.NotificationColorUtil;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RemoteInputViewExtImpl extends RemoteInputViewExt implements OplusNotificationEx {
    public static final Companion Companion = new Companion();
    private static final String REMOTE_INPUI_VIEW = "RemoteInputView";
    private static final String TAG = "RemoteInputViewExtImpl";
    private final Context context;
    private final Lazy notificationMaterialColorEx$delegate = LazyKt__LazyJVMKt.lazy(new RemoteInputViewExtImpl$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public RemoteInputViewExtImpl(Context context) {
        this.context = context;
    }

    private final NotificationMaterialColorEx getNotificationMaterialColorEx() {
        return (NotificationMaterialColorEx) this.notificationMaterialColorEx$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputViewExt
    public void checkRegister(RemoteInputView remoteInputView) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            boolean zIsShown = remoteInputView.isShown();
            int windowVisibility = remoteInputView.getWindowVisibility();
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("RemoteInputViewExtImpl-->", "SystemUi--Notification", OplusLockIconView$$ExternalSyntheticOutline0.m(" isShown: ", windowVisibility, ", windowVisibility: ", ", isAttachedToWindow: ", zIsShown), remoteInputView.isAttachedToWindow());
        }
        if (remoteInputView.isShown() && remoteInputView.getWindowVisibility() == 0 && remoteInputView.isAttachedToWindow()) {
            remoteInputView.registerBackCallback();
        } else {
            remoteInputView.unregisterBackCallback();
        }
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputViewExt
    public void forceUnRegister(ViewRootImpl viewRootImpl) {
        WindowOnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback topCallback = (viewRootImpl == null || (onBackInvokedDispatcher = viewRootImpl.getOnBackInvokedDispatcher()) == null) ? null : onBackInvokedDispatcher.getTopCallback();
        if (topCallback == null || !StringsKt__StringsKt.contains((CharSequence) topCallback.toString(), (CharSequence) REMOTE_INPUI_VIEW, false)) {
            return;
        }
        viewRootImpl.getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(topCallback);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "RemoteInputViewExtImpl--> top callback is remoteInputView, need unregister");
        }
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputViewExt
    public final int getEditBgColor(int i) {
        return NotificationColorUtil.getRemoteInputEditBgColor(this.context, i);
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputViewExt
    public ColorStateList getRemoteTextColor(ColorStateList colorStateList) {
        return NotificationColorUtil.getRemoteInputMessageTextColor(this.context, colorStateList);
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputViewExt
    public final int getRemoteTextHintColor(int i) {
        return NotificationColorUtil.getRemoteInputTextHintColor(this.context, i);
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputViewExt
    public void onVisibilityChanged(int i, ExpandableNotificationRow expandableNotificationRow, LinearLayout linearLayout, RemoteInputView.RemoteEditText remoteEditText) {
        if (i == 0) {
            MaterialColorMode colorModeForRow = getNotificationMaterialColorEx().getColorModeForRow(expandableNotificationRow);
            NotificationColorPalette notificationColorPaletteFrom = NotificationColorPalette.Companion.from(colorModeForRow);
            boolean zIsNeedChangeColor = colorModeForRow.isNeedChangeColor();
            ColorStateList colorStateListValueOf = zIsNeedChangeColor ? ColorStateList.valueOf(notificationColorPaletteFrom.getPrimaryLabelColor()) : getRemoteTextColor(this.context.getColorStateList(R.color.remote_input_text));
            colorStateListValueOf.getClass();
            int secondaryColorLabel = zIsNeedChangeColor ? notificationColorPaletteFrom.getSecondaryColorLabel() : NotificationColorUtil.getRemoteInputTextHintColor(this.context, this.context.getColor(R.color.remote_input_hint));
            int buttonBackgroundColor = zIsNeedChangeColor ? notificationColorPaletteFrom.getButtonBackgroundColor() : NotificationColorUtil.getRemoteInputEditBgColor(this.context, this.context.getColor(android.R.color.search_url_text_material_light));
            remoteEditText.setTextColor(colorStateListValueOf);
            remoteEditText.setHintTextColor(secondaryColorLabel);
            Drawable background = linearLayout.getBackground();
            GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
            if (gradientDrawable != null) {
                gradientDrawable.setColor(buttonBackgroundColor);
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputViewExt
    public void setImageTintList(ImageButton imageButton, ColorStateList colorStateList) {
        imageButton.setImageTintList(null);
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputViewExt
    public void setRemoteEditImeVisible(NotificationEntry notificationEntry, boolean z) {
        notificationEntry.mRemoteEditImeVisible = z;
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputViewExt
    public void setSendImageDrawable(ImageButton imageButton) {
        if (imageButton != null) {
            imageButton.setImageDrawable(this.context.getDrawable(R.drawable.remote_input_send));
        }
    }
}
