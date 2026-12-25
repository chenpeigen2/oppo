package com.android.systemui.privacy;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.settingslib.Utils;
import com.android.systemui.DependencyEx;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo$$ExternalSyntheticOutline0;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.common.dialog.OplusQsDialogBlurBackgroundEx;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PrivacyDialogDelegate implements SystemUIDialog.Delegate {
    private final View.OnClickListener clickListener;
    private final Context context;
    private final List<WeakReference<OnDialogDismissed>> dismissListeners = new ArrayList();
    private final AtomicBoolean dismissed = new AtomicBoolean(false);
    private final String enterpriseText;
    private final List<PrivacyElement> list;
    private final String phonecall;
    public ViewGroup rootView;
    private final SystemUIDialog.Factory systemUIDialogFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        PrivacyDialogDelegate create(Context context, List<PrivacyElement> list, Function4 function4);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface OnDialogDismissed {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class PrivacyElement {
        public final boolean active;
        private final CharSequence applicationName;
        private final CharSequence attributionLabel;
        private final CharSequence attributionTag;
        private final StringBuilder builder;
        public final boolean enterprise;
        public final long lastActiveTimestamp;
        private final Intent navigationIntent;
        private final String packageName;
        private final CharSequence permGroupName;
        public final boolean phoneCall;
        private final CharSequence proxyLabel;
        private final PrivacyType type;
        public final int userId;

        public PrivacyElement(PrivacyType privacyType, String str, int i, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, long j, boolean z, boolean z2, boolean z3, CharSequence charSequence5, Intent intent) {
            this.type = privacyType;
            this.packageName = str;
            this.userId = i;
            this.applicationName = charSequence;
            this.attributionTag = charSequence2;
            this.attributionLabel = charSequence3;
            this.proxyLabel = charSequence4;
            this.lastActiveTimestamp = j;
            this.active = z;
            this.enterprise = z2;
            this.phoneCall = z3;
            this.permGroupName = charSequence5;
            this.navigationIntent = intent;
            StringBuilder sb = new StringBuilder("PrivacyElement(");
            this.builder = sb;
            sb.append("type=" + privacyType.getLogName());
            sb.append(", packageName=" + str);
            sb.append(", userId=" + i);
            sb.append(", appName=" + ((Object) charSequence));
            if (charSequence2 != null) {
                sb.append(", attributionTag=" + ((Object) charSequence2));
            }
            if (charSequence3 != null) {
                sb.append(", attributionLabel=" + ((Object) charSequence3));
            }
            if (charSequence4 != null) {
                sb.append(", proxyLabel=" + ((Object) charSequence4));
            }
            sb.append(", lastActive=" + j);
            if (z) {
                sb.append(", active");
            }
            if (z2) {
                sb.append(", enterprise");
            }
            if (z3) {
                sb.append(", phoneCall");
            }
            sb.append(", permGroupName=" + ((Object) charSequence5) + ")");
            if (intent != null) {
                sb.append(", navigationIntent=" + intent);
            }
        }

        public final PrivacyType component1() {
            return this.type;
        }

        public final CharSequence component12() {
            return this.permGroupName;
        }

        public final Intent component13() {
            return this.navigationIntent;
        }

        public final String component2() {
            return this.packageName;
        }

        public final CharSequence component4() {
            return this.applicationName;
        }

        public final CharSequence component5() {
            return this.attributionTag;
        }

        public final CharSequence component6() {
            return this.attributionLabel;
        }

        public final CharSequence component7() {
            return this.proxyLabel;
        }

        public final PrivacyElement copy(PrivacyType privacyType, String str, int i, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, long j, boolean z, boolean z2, boolean z3, CharSequence charSequence5, Intent intent) {
            return new PrivacyElement(privacyType, str, i, charSequence, charSequence2, charSequence3, charSequence4, j, z, z2, z3, charSequence5, intent);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PrivacyElement)) {
                return false;
            }
            PrivacyElement privacyElement = (PrivacyElement) obj;
            return this.type == privacyElement.type && Intrinsics.areEqual(this.packageName, privacyElement.packageName) && this.userId == privacyElement.userId && Intrinsics.areEqual(this.applicationName, privacyElement.applicationName) && Intrinsics.areEqual(this.attributionTag, privacyElement.attributionTag) && Intrinsics.areEqual(this.attributionLabel, privacyElement.attributionLabel) && Intrinsics.areEqual(this.proxyLabel, privacyElement.proxyLabel) && this.lastActiveTimestamp == privacyElement.lastActiveTimestamp && this.active == privacyElement.active && this.enterprise == privacyElement.enterprise && this.phoneCall == privacyElement.phoneCall && Intrinsics.areEqual(this.permGroupName, privacyElement.permGroupName) && Intrinsics.areEqual(this.navigationIntent, privacyElement.navigationIntent);
        }

        public final boolean getActive() {
            return this.active;
        }

        public final CharSequence getApplicationName() {
            return this.applicationName;
        }

        public final CharSequence getAttributionLabel() {
            return this.attributionLabel;
        }

        public final CharSequence getAttributionTag() {
            return this.attributionTag;
        }

        public final boolean getEnterprise() {
            return this.enterprise;
        }

        public final long getLastActiveTimestamp() {
            return this.lastActiveTimestamp;
        }

        public final Intent getNavigationIntent() {
            return this.navigationIntent;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final CharSequence getPermGroupName() {
            return this.permGroupName;
        }

        public final boolean getPhoneCall() {
            return this.phoneCall;
        }

        public final CharSequence getProxyLabel() {
            return this.proxyLabel;
        }

        public final PrivacyType getType() {
            return this.type;
        }

        public final int getUserId() {
            return this.userId;
        }

        public final int hashCode() {
            int iM = KeyGestureConfirmInfo$$ExternalSyntheticOutline0.m(this.applicationName, MonoSpline$$ExternalSyntheticOutline0.m(this.userId, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, 31, this.packageName), 31), 31);
            CharSequence charSequence = this.attributionTag;
            int iHashCode = (iM + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
            CharSequence charSequence2 = this.attributionLabel;
            int iHashCode2 = (iHashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
            CharSequence charSequence3 = this.proxyLabel;
            int iM2 = KeyGestureConfirmInfo$$ExternalSyntheticOutline0.m(this.permGroupName, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode2 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31, 31, this.lastActiveTimestamp), 31, this.active), 31, this.enterprise), 31, this.phoneCall), 31);
            Intent intent = this.navigationIntent;
            return iM2 + (intent != null ? intent.hashCode() : 0);
        }

        public String toString() {
            return this.builder.toString();
        }
    }

    public PrivacyDialogDelegate(Context context, List<PrivacyElement> list, Function4 function4, SystemUIDialog.Factory factory) {
        this.context = context;
        this.list = list;
        this.systemUIDialogFactory = factory;
        Utils.getColorAttrDefaultColor(R.attr.colorPrimary, 0, context);
        this.enterpriseText = FileProvider$$ExternalSyntheticOutline0.m(" ", context.getString(com.android.systemui.R.string.ongoing_privacy_dialog_enterprise));
        this.phonecall = context.getString(com.android.systemui.R.string.ongoing_privacy_dialog_phonecall);
        PrivacyDialogDelegate$clickListener$1 privacyDialogDelegate$clickListener$1 = new PrivacyDialogDelegate$clickListener$1();
        privacyDialogDelegate$clickListener$1.$activityStarter = function4;
        privacyDialogDelegate$clickListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.clickListener = privacyDialogDelegate$clickListener$1;
    }

    public final void addOnDismissListener(OnDialogDismissed onDialogDismissed) {
        if (!this.dismissed.get()) {
            this.dismissListeners.add(new WeakReference<>(onDialogDismissed));
            return;
        }
        PrivacyDialogController privacyDialogController = ((PrivacyDialogController$onDialogDismissed$1) onDialogDismissed).this$0;
        privacyDialogController.privacyLogger.logPrivacyDialogDismissed();
        privacyDialogController.uiEventLogger.log(PrivacyDialogEvent.PRIVACY_DIALOG_DISMISSED);
        privacyDialogController.dialog = null;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeCreate(Dialog dialog, Bundle bundle) {
        super.beforeCreate(dialog, bundle);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
        super.beforeDismiss(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public SystemUIDialog createDialog() {
        return this.systemUIDialogFactory.create(this, this.context, com.android.systemui.R.style.PrivacyDialog, true, true);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.dispatchTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
        return super.getBackAnimationSpec(function0);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
        return super.getHeight(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
        return super.getWidth(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
        super.onConfigurationChanged(dialog, configuration);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public void onCreate(SystemUIDialog systemUIDialog, Bundle bundle) {
        Drawable background;
        int i;
        Window window = systemUIDialog.getWindow();
        if (window != null) {
            window.getAttributes().setFitInsetsTypes(window.getAttributes().getFitInsetsTypes() | WindowInsets.Type.statusBars());
            window.getAttributes().receiveInsetsIgnoringZOrder = true;
            window.setGravity(49);
        }
        systemUIDialog.setTitle(com.android.systemui.R.string.ongoing_privacy_dialog_a11y_title);
        systemUIDialog.setContentView(com.android.systemui.R.layout.privacy_dialog);
        ViewGroup viewGroup = (ViewGroup) systemUIDialog.requireViewById(com.android.systemui.R.id.root);
        this.rootView = viewGroup;
        if (viewGroup == null) {
            viewGroup = null;
        }
        Drawable background2 = viewGroup.getBackground();
        AutoBlurDrawable autoBlurDrawable = background2 instanceof AutoBlurDrawable ? (AutoBlurDrawable) background2 : null;
        if (autoBlurDrawable == null || (background = autoBlurDrawable.getDefaultDrawable()) == null) {
            ViewGroup viewGroup2 = this.rootView;
            if (viewGroup2 == null) {
                viewGroup2 = null;
            }
            background = viewGroup2.getBackground();
        }
        OplusQsDialogBlurBackgroundEx oplusQsDialogBlurBackgroundEx = (OplusQsDialogBlurBackgroundEx) DependencyEx.sDependency.getDependency(OplusQsDialogBlurBackgroundEx.class);
        ViewGroup viewGroup3 = this.rootView;
        if (viewGroup3 == null) {
            viewGroup3 = null;
        }
        Drawable drawableProvidePrivacyBackground = oplusQsDialogBlurBackgroundEx.providePrivacyBackground(viewGroup3, background);
        ViewGroup viewGroup4 = this.rootView;
        if (viewGroup4 == null) {
            viewGroup4 = null;
        }
        viewGroup4.setBackground(drawableProvidePrivacyBackground);
        for (PrivacyElement privacyElement : this.list) {
            ViewGroup viewGroup5 = this.rootView;
            if (viewGroup5 == null) {
                viewGroup5 = null;
            }
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
            ViewGroup viewGroup6 = this.rootView;
            if (viewGroup6 == null) {
                viewGroup6 = null;
            }
            ViewGroup viewGroup7 = (ViewGroup) layoutInflaterFrom.inflate(com.android.systemui.R.layout.privacy_dialog_item, viewGroup6, false);
            PrivacyType type = privacyElement.getType();
            Context context = this.context;
            int iOrdinal = type.ordinal();
            if (iOrdinal == 0) {
                i = com.android.systemui.R.drawable.privacy_item_circle_camera;
            } else if (iOrdinal == 1) {
                i = com.android.systemui.R.drawable.privacy_item_circle_microphone;
            } else if (iOrdinal == 2) {
                i = com.android.systemui.R.drawable.privacy_item_circle_location;
            } else {
                if (iOrdinal != 3) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                i = com.android.systemui.R.drawable.privacy_item_circle_media_projection;
            }
            LayerDrawable layerDrawable = (LayerDrawable) context.getDrawable(i);
            ImageView imageView = (ImageView) viewGroup7.requireViewById(com.android.systemui.R.id.icon);
            imageView.setImageDrawable(layerDrawable);
            imageView.setContentDescription(privacyElement.getType().getName(imageView.getContext()));
            int i2 = privacyElement.getActive() ? com.android.systemui.R.string.ongoing_privacy_dialog_using_op : com.android.systemui.R.string.ongoing_privacy_dialog_recent_op;
            CharSequence applicationName = privacyElement.getPhoneCall() ? this.phonecall : privacyElement.getApplicationName();
            if (privacyElement.getEnterprise()) {
                applicationName = TextUtils.concat(applicationName, this.enterpriseText);
            }
            CharSequence string = this.context.getString(i2, applicationName);
            CharSequence attributionLabel = privacyElement.getAttributionLabel();
            CharSequence proxyLabel = privacyElement.getProxyLabel();
            String string2 = (attributionLabel == null || proxyLabel == null) ? attributionLabel != null ? this.context.getString(com.android.systemui.R.string.ongoing_privacy_dialog_attribution_label, attributionLabel) : proxyLabel != null ? this.context.getString(com.android.systemui.R.string.ongoing_privacy_dialog_attribution_text, proxyLabel) : null : this.context.getString(com.android.systemui.R.string.ongoing_privacy_dialog_attribution_proxy_label, attributionLabel, proxyLabel);
            if (string2 != null) {
                string = TextUtils.concat(string, " ", string2);
            }
            ((TextView) viewGroup7.requireViewById(com.android.systemui.R.id.text)).setText(string);
            if (privacyElement.getPhoneCall()) {
                viewGroup7.requireViewById(com.android.systemui.R.id.chevron).setVisibility(8);
            }
            viewGroup7.setTag(privacyElement);
            if (!privacyElement.getPhoneCall()) {
                viewGroup7.setOnClickListener(this.clickListener);
            }
            viewGroup5.addView(viewGroup7);
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onStart(Dialog dialog) {
        super.onStart(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public void onStop(SystemUIDialog systemUIDialog) {
        this.dismissed.set(true);
        Iterator<WeakReference<OnDialogDismissed>> it = this.dismissListeners.iterator();
        while (it.hasNext()) {
            WeakReference<OnDialogDismissed> next = it.next();
            it.remove();
            OnDialogDismissed onDialogDismissed = next.get();
            if (onDialogDismissed != null) {
                PrivacyDialogController privacyDialogController = ((PrivacyDialogController$onDialogDismissed$1) onDialogDismissed).this$0;
                privacyDialogController.privacyLogger.logPrivacyDialogDismissed();
                privacyDialogController.uiEventLogger.log(PrivacyDialogEvent.PRIVACY_DIALOG_DISMISSED);
                privacyDialogController.dialog = null;
            }
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.onTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
        super.onWindowFocusChanged(dialog, z);
    }
}
