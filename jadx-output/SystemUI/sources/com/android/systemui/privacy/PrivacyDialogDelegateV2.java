package com.android.systemui.privacy;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.android.systemui.R;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo$$ExternalSyntheticOutline0;
import com.android.systemui.animation.ViewHierarchyAnimator;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.animation.view.LaunchableFrameLayout;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.util.DialogKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Triple;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PrivacyDialogDelegateV2 implements SystemUIDialog.Delegate {
    public static final Companion Companion = new Companion();
    private static final String LOG_TAG = "PrivacyDialogV2";
    private static final String REVIEW_PERMISSION_USAGE = "android.intent.action.REVIEW_PERMISSION_USAGE";
    private final Function2 closeApp;
    private final Context context;
    private View.OnLayoutChangeListener decorViewLayoutListener;
    private final List<WeakReference<OnDialogDismissed>> dismissListeners = new ArrayList();
    private final AtomicBoolean dismissed = new AtomicBoolean(false);
    private final List<PrivacyElement> list;
    private final Function3 manageApp;
    private final Function0 openPrivacyDashboard;
    private final SystemUIDialog.Factory systemUIDialogFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        PrivacyDialogDelegateV2 create(Context context, List<PrivacyElement> list, Function3 function3, Function2 function2, Function0 function0);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface OnDialogDismissed {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PrivacyElement {
        private final CharSequence applicationName;
        private final CharSequence attributionLabel;
        private final CharSequence attributionTag;
        private final StringBuilder builder;
        public final boolean isActive;
        public final boolean isPhoneCall;
        public final boolean isService;
        public final long lastActiveTimestamp;
        private final Intent navigationIntent;
        private final String packageName;
        private final String permGroupName;
        private final CharSequence proxyLabel;
        private final PrivacyType type;
        public final int userId;

        public PrivacyElement(PrivacyType privacyType, String str, int i, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, long j, boolean z, boolean z2, boolean z3, String str2, Intent intent) {
            this.type = privacyType;
            this.packageName = str;
            this.userId = i;
            this.applicationName = charSequence;
            this.attributionTag = charSequence2;
            this.attributionLabel = charSequence3;
            this.proxyLabel = charSequence4;
            this.lastActiveTimestamp = j;
            this.isActive = z;
            this.isPhoneCall = z2;
            this.isService = z3;
            this.permGroupName = str2;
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
                sb.append(", phoneCall");
            }
            if (z3) {
                sb.append(", service");
            }
            sb.append(", permGroupName=" + str2);
            sb.append(", navigationIntent=" + intent + ")");
        }

        public final PrivacyType component1() {
            return this.type;
        }

        public final String component12() {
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

        public final PrivacyElement copy(PrivacyType privacyType, String str, int i, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, long j, boolean z, boolean z2, boolean z3, String str2, Intent intent) {
            return new PrivacyElement(privacyType, str, i, charSequence, charSequence2, charSequence3, charSequence4, j, z, z2, z3, str2, intent);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PrivacyElement)) {
                return false;
            }
            PrivacyElement privacyElement = (PrivacyElement) obj;
            return this.type == privacyElement.type && Intrinsics.areEqual(this.packageName, privacyElement.packageName) && this.userId == privacyElement.userId && Intrinsics.areEqual(this.applicationName, privacyElement.applicationName) && Intrinsics.areEqual(this.attributionTag, privacyElement.attributionTag) && Intrinsics.areEqual(this.attributionLabel, privacyElement.attributionLabel) && Intrinsics.areEqual(this.proxyLabel, privacyElement.proxyLabel) && this.lastActiveTimestamp == privacyElement.lastActiveTimestamp && this.isActive == privacyElement.isActive && this.isPhoneCall == privacyElement.isPhoneCall && this.isService == privacyElement.isService && Intrinsics.areEqual(this.permGroupName, privacyElement.permGroupName) && Intrinsics.areEqual(this.navigationIntent, privacyElement.navigationIntent);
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

        public final long getLastActiveTimestamp() {
            return this.lastActiveTimestamp;
        }

        public final Intent getNavigationIntent() {
            return this.navigationIntent;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final String getPermGroupName() {
            return this.permGroupName;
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
            return this.navigationIntent.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m((iHashCode2 + (charSequence3 != null ? charSequence3.hashCode() : 0)) * 31, 31, this.lastActiveTimestamp), 31, this.isActive), 31, this.isPhoneCall), 31, this.isService), 31, this.permGroupName);
        }

        public String toString() {
            return this.builder.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.privacy.PrivacyDialogDelegateV2$onCreate$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    ((PrivacyDialogDelegateV2) this.this$0).openPrivacyDashboard.invoke();
                    break;
                case 1:
                    Object tag = view.getTag();
                    if (tag != null) {
                        PrivacyElement privacyElement = (PrivacyElement) tag;
                        ((PrivacyDialogDelegateV2) this.this$0).manageApp.invoke(privacyElement.getPackageName(), Integer.valueOf(privacyElement.getUserId()), privacyElement.getNavigationIntent());
                        break;
                    }
                    break;
                default:
                    ((SystemUIDialog) this.this$0).dismiss();
                    break;
            }
        }
    }

    public PrivacyDialogDelegateV2(Context context, List<PrivacyElement> list, Function3 function3, Function2 function2, Function0 function0, SystemUIDialog.Factory factory) {
        this.context = context;
        this.list = list;
        this.manageApp = function3;
        this.closeApp = function2;
        this.openPrivacyDashboard = function0;
        this.systemUIDialogFactory = factory;
    }

    public static final void access$closeAppTransition(PrivacyDialogDelegateV2 privacyDialogDelegateV2, SystemUIDialog systemUIDialog, String str, int i) {
        ViewGroup viewGroup = (ViewGroup) systemUIDialog.requireViewById(R.id.privacy_dialog_items_container);
        int childCount = viewGroup.getChildCount();
        boolean z = false;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            Button button = (Button) childAt.findViewById(R.id.privacy_dialog_close_app_button);
            if (button != null && button.getTag() != null) {
                PrivacyElement privacyElement = (PrivacyElement) button.getTag();
                if (Intrinsics.areEqual(privacyElement.getPackageName(), str) && privacyElement.getUserId() == i) {
                    childAt.setEnabled(false);
                    View viewFindViewById = childAt.findViewById(R.id.privacy_dialog_item_header_expand_toggle);
                    viewFindViewById.getClass();
                    ((ImageView) viewFindViewById).setVisibility(8);
                    CharSequence applicationName = privacyElement.getApplicationName();
                    View viewFindViewById2 = childAt.findViewById(R.id.privacy_dialog_item_header_icon);
                    viewFindViewById2.getClass();
                    privacyDialogDelegateV2.updateIconView((ImageView) viewFindViewById2, privacyDialogDelegateV2.getMutableDrawable(R.drawable.privacy_dialog_check_icon), false);
                    String string = privacyDialogDelegateV2.context.getString(R.string.privacy_dialog_close_app_message, applicationName);
                    View viewFindViewById3 = childAt.findViewById(R.id.privacy_dialog_item_header_summary);
                    viewFindViewById3.getClass();
                    TextView textView = (TextView) viewFindViewById3;
                    textView.setText(string);
                    textView.setContentDescription(string);
                    View viewFindViewById4 = childAt.findViewById(R.id.privacy_dialog_item_header_expanded_layout);
                    viewFindViewById4.getClass();
                    if (viewFindViewById4.getVisibility() == 0) {
                        viewFindViewById4.setVisibility(8);
                        z = true;
                    }
                }
            }
        }
        if (z) {
            ViewHierarchyAnimator.Companion companion = ViewHierarchyAnimator.Companion;
            Window window = systemUIDialog.getWindow();
            window.getClass();
            ViewHierarchyAnimator.Companion.animateNextUpdate$default(companion, window.getDecorView(), null, 0L, false, 30);
        }
    }

    public final void addOnDismissListener(OnDialogDismissed onDialogDismissed) {
        if (!this.dismissed.get()) {
            this.dismissListeners.add(new WeakReference<>(onDialogDismissed));
            return;
        }
        PrivacyDialogControllerV2 privacyDialogControllerV2 = ((PrivacyDialogControllerV2$onDialogDismissed$1) onDialogDismissed).this$0;
        privacyDialogControllerV2.privacyLogger.logPrivacyDialogDismissed();
        privacyDialogControllerV2.uiEventLogger.log(PrivacyDialogEvent.PRIVACY_DIALOG_DISMISSED);
        privacyDialogControllerV2.dialog = null;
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
        SystemUIDialog systemUIDialogCreate = this.systemUIDialogFactory.create(this, this.context, R.style.Theme_PrivacyDialog, true, true);
        Triple<LaunchableFrameLayout, LaunchableFrameLayout, View.OnLayoutChangeListener> tripleMaybeForceFullscreen = DialogKt.maybeForceFullscreen(systemUIDialogCreate, false);
        this.decorViewLayoutListener = tripleMaybeForceFullscreen != null ? (View.OnLayoutChangeListener) tripleMaybeForceFullscreen.component3() : null;
        return systemUIDialogCreate;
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

    public final Drawable getMutableDrawable(int i) {
        Drawable drawable = this.context.getDrawable(i);
        drawable.getClass();
        return drawable.mutate();
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
        return super.getWidth(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
        super.onConfigurationChanged(dialog, configuration);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0111 A[PHI: r15 r16 r17
  0x0111: PHI (r15v6 android.graphics.drawable.Drawable) = (r15v1 android.graphics.drawable.Drawable), (r15v14 android.graphics.drawable.Drawable) binds: [B:43:0x010c, B:41:0x0109] A[DONT_GENERATE, DONT_INLINE]
  0x0111: PHI (r16v2 java.util.Iterator) = (r16v0 java.util.Iterator), (r16v3 java.util.Iterator) binds: [B:43:0x010c, B:41:0x0109] A[DONT_GENERATE, DONT_INLINE]
  0x0111: PHI (r17v2 boolean) = (r17v0 boolean), (r17v3 boolean) binds: [B:43:0x010c, B:41:0x0109] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d6  */
    /* JADX WARN: Type inference failed for: r0v16, types: [android.view.LayoutInflater] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v22, types: [android.content.pm.PackageItemInfo] */
    /* JADX WARN: Type inference failed for: r0v33, types: [android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r0v56, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r0v97 */
    /* JADX WARN: Type inference failed for: r0v98 */
    /* JADX WARN: Type inference failed for: r10v1, types: [android.content.pm.PackageManager] */
    /* JADX WARN: Type inference failed for: r10v8, types: [android.view.LayoutInflater] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r15v0, types: [android.content.pm.PackageManager] */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.view.View, android.widget.Button] */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.android.systemui.privacy.PrivacyDialogDelegateV2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v11, types: [android.view.LayoutInflater] */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.widget.ImageView] */
    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(com.android.systemui.statusbar.phone.SystemUIDialog r19, android.os.Bundle r20) throws android.content.res.Resources.NotFoundException, android.content.pm.PackageManager.NameNotFoundException {
        /*
            Method dump skipped, instructions count: 837
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.privacy.PrivacyDialogDelegateV2.onCreate(com.android.systemui.statusbar.phone.SystemUIDialog, android.os.Bundle):void");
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
                PrivacyDialogControllerV2 privacyDialogControllerV2 = ((PrivacyDialogControllerV2$onDialogDismissed$1) onDialogDismissed).this$0;
                privacyDialogControllerV2.privacyLogger.logPrivacyDialogDismissed();
                privacyDialogControllerV2.uiEventLogger.log(PrivacyDialogEvent.PRIVACY_DIALOG_DISMISSED);
                privacyDialogControllerV2.dialog = null;
            }
        }
        if (this.decorViewLayoutListener != null) {
            Window window = systemUIDialog.getWindow();
            window.getClass();
            window.getDecorView().removeOnLayoutChangeListener(this.decorViewLayoutListener);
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

    public final void updateExpansion(AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat, View view, View view2, ImageView imageView) {
        AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat2 = AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE;
        view2.setVisibility(Intrinsics.areEqual(accessibilityActionCompat, accessibilityActionCompat2) ? 8 : 0);
        imageView.setImageResource(Intrinsics.areEqual(accessibilityActionCompat, accessibilityActionCompat2) ? R.drawable.privacy_dialog_expand_toggle_down : R.drawable.privacy_dialog_expand_toggle_up);
        String string = this.context.getString(Intrinsics.areEqual(accessibilityActionCompat, accessibilityActionCompat2) ? R.string.privacy_dialog_expand_action : R.string.privacy_dialog_collapse_action);
        ViewCompat.replaceAccessibilityAction(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK, string, null);
        if (Intrinsics.areEqual(accessibilityActionCompat, accessibilityActionCompat2)) {
            accessibilityActionCompat2 = AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND;
        }
        ViewCompat.replaceAccessibilityAction(view, accessibilityActionCompat2, string, PrivacyDialogDelegateV2$updateExpansion$expandCollapseAccessibilityListener$1.INSTANCE);
        ViewCompat.removeActionWithId(accessibilityActionCompat.getId(), view);
        ViewCompat.notifyViewAccessibilityStateChangedIfNeeded(0, view);
    }

    public final void updateIconView(ImageView imageView, Drawable drawable, boolean z) {
        Context context = this.context;
        drawable.setTint(z ? context.getColor(android.R.color.primary_text_disable_only_holo_dark) : context.getColor(android.R.color.primary_text_holo_light));
        Drawable mutableDrawable = getMutableDrawable(R.drawable.privacy_dialog_background_circle);
        Context context2 = this.context;
        mutableDrawable.setTint(z ? context2.getColor(android.R.color.profile_badge_3_dark) : context2.getColor(android.R.color.safe_mode_text));
        int dimension = (int) this.context.getResources().getDimension(R.dimen.ongoing_appops_dialog_circle_size);
        int dimension2 = (int) this.context.getResources().getDimension(R.dimen.ongoing_appops_dialog_icon_size);
        Companion.getClass();
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{mutableDrawable, drawable});
        layerDrawable.setLayerSize(0, dimension, dimension);
        layerDrawable.setLayerGravity(0, 17);
        layerDrawable.setLayerSize(1, dimension2, dimension2);
        layerDrawable.setLayerGravity(1, 17);
        imageView.setImageDrawable(layerDrawable);
    }
}
