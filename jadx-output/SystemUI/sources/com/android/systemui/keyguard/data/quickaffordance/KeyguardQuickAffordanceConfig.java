package com.android.systemui.keyguard.data.quickaffordance;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.metadata.UtilsKt$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.shared.quickaffordance.ActivationState;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface KeyguardQuickAffordanceConfig {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String APP_PACKAGE_NAME_PLACEHOLDER = "$packageName";

        public final Intent appStoreIntent(Context context, String str) {
            if (str != null && str.length() != 0) {
                String string = context.getString(R.string.config_appStorePackageName);
                String string2 = context.getString(R.string.config_appStoreAppLinkTemplate);
                if (string.length() != 0 && string2.length() != 0) {
                    if (StringsKt__StringsKt.contains((CharSequence) string2, (CharSequence) APP_PACKAGE_NAME_PLACEHOLDER, false)) {
                        Intent intentM = UtilsKt$$ExternalSyntheticOutline0.m("android.intent.action.VIEW", string);
                        intentM.setData(Uri.parse(StringsKt__StringsJVMKt.replace(string2, APP_PACKAGE_NAME_PLACEHOLDER, str, false)));
                        return intentM;
                    }
                    Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
                }
            }
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public abstract class OnTriggeredResult {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes3.dex */
        public final class Handled extends OnTriggeredResult {
            public final boolean actionLaunched;

            public Handled(boolean z) {
                this.actionLaunched = z;
            }

            public final Handled copy(boolean z) {
                return new Handled(z);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Handled) && this.actionLaunched == ((Handled) obj).actionLaunched;
            }

            public final boolean getActionLaunched() {
                return this.actionLaunched;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.actionLaunched);
            }

            public String toString() {
                return OplusLockIconView$$ExternalSyntheticOutline0.m("Handled(actionLaunched=", ")", this.actionLaunched);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ShowDialog extends OnTriggeredResult {
            private final AlertDialog dialog;
            private final Expandable expandable;

            public ShowDialog(AlertDialog alertDialog, Expandable expandable) {
                this.dialog = alertDialog;
                this.expandable = expandable;
            }

            public final AlertDialog component1() {
                return this.dialog;
            }

            public final Expandable component2() {
                return this.expandable;
            }

            public final ShowDialog copy(AlertDialog alertDialog, Expandable expandable) {
                return new ShowDialog(alertDialog, expandable);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ShowDialog)) {
                    return false;
                }
                ShowDialog showDialog = (ShowDialog) obj;
                return Intrinsics.areEqual(this.dialog, showDialog.dialog) && Intrinsics.areEqual(this.expandable, showDialog.expandable);
            }

            public final AlertDialog getDialog() {
                return this.dialog;
            }

            public final Expandable getExpandable() {
                return this.expandable;
            }

            public final int hashCode() {
                int iHashCode = this.dialog.hashCode() * 31;
                Expandable expandable = this.expandable;
                return iHashCode + (expandable == null ? 0 : expandable.hashCode());
            }

            public String toString() {
                return "ShowDialog(dialog=" + this.dialog + ", expandable=" + this.expandable + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class StartActivity extends OnTriggeredResult {
            public final boolean canShowWhileLocked;
            private final Intent intent;

            public StartActivity(Intent intent, boolean z) {
                this.intent = intent;
                this.canShowWhileLocked = z;
            }

            public final Intent component1() {
                return this.intent;
            }

            public final StartActivity copy(Intent intent, boolean z) {
                return new StartActivity(intent, z);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof StartActivity)) {
                    return false;
                }
                StartActivity startActivity = (StartActivity) obj;
                return Intrinsics.areEqual(this.intent, startActivity.intent) && this.canShowWhileLocked == startActivity.canShowWhileLocked;
            }

            public final boolean getCanShowWhileLocked() {
                return this.canShowWhileLocked;
            }

            public final Intent getIntent() {
                return this.intent;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.canShowWhileLocked) + (this.intent.hashCode() * 31);
            }

            public String toString() {
                return "StartActivity(intent=" + this.intent + ", canShowWhileLocked=" + this.canShowWhileLocked + ")";
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public abstract class PickerScreenState {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Default extends PickerScreenState {
            private final Intent configureIntent;

            public Default(Intent intent) {
                this.configureIntent = intent;
            }

            public final Intent component1() {
                return this.configureIntent;
            }

            public final Default copy(Intent intent) {
                return new Default(intent);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Default) && Intrinsics.areEqual(this.configureIntent, ((Default) obj).configureIntent);
            }

            public final Intent getConfigureIntent() {
                return this.configureIntent;
            }

            public final int hashCode() {
                Intent intent = this.configureIntent;
                if (intent == null) {
                    return 0;
                }
                return intent.hashCode();
            }

            public String toString() {
                return "Default(configureIntent=" + this.configureIntent + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Disabled extends PickerScreenState {
            private final Intent actionIntent;
            private final String actionText;
            private final String explanation;

            public Disabled(String str, String str2, Intent intent) {
                this.explanation = str;
                this.actionText = str2;
                this.actionIntent = intent;
                if (str.length() <= 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Explanation must not be empty!");
                    throw null;
                }
                if ((str2 == null || str2.length() == 0) && intent == null) {
                    return;
                }
                if (str2 == null || str2.length() == 0 || intent == null) {
                    Path$$ExternalSyntheticBUOutline0.m$1("actionText and actionIntent must either both be null/empty or both be\nnon-null and non-empty!");
                    throw null;
                }
            }

            public final String component1() {
                return this.explanation;
            }

            public final String component2() {
                return this.actionText;
            }

            public final Intent component3() {
                return this.actionIntent;
            }

            public final Disabled copy(String str, String str2, Intent intent) {
                return new Disabled(str, str2, intent);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Disabled)) {
                    return false;
                }
                Disabled disabled = (Disabled) obj;
                return Intrinsics.areEqual(this.explanation, disabled.explanation) && Intrinsics.areEqual(this.actionText, disabled.actionText) && Intrinsics.areEqual(this.actionIntent, disabled.actionIntent);
            }

            public final Intent getActionIntent() {
                return this.actionIntent;
            }

            public final String getActionText() {
                return this.actionText;
            }

            public final String getExplanation() {
                return this.explanation;
            }

            public final int hashCode() {
                int iHashCode = this.explanation.hashCode() * 31;
                String str = this.actionText;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                Intent intent = this.actionIntent;
                return iHashCode2 + (intent != null ? intent.hashCode() : 0);
            }

            public String toString() {
                String str = this.explanation;
                String str2 = this.actionText;
                Intent intent = this.actionIntent;
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Disabled(explanation=", str, ", actionText=", str2, ", actionIntent=");
                sbM.append(intent);
                sbM.append(")");
                return sbM.toString();
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class UnavailableOnDevice extends PickerScreenState {
            public static final UnavailableOnDevice INSTANCE = new UnavailableOnDevice();
        }
    }

    String getKey();

    Flow getLockScreenState();

    default boolean getOnTriggeredWithKeyguardExit() {
        return false;
    }

    int getPickerIconResourceId();

    default Object getPickerScreenState(Continuation continuation) {
        return new PickerScreenState.Default(null);
    }

    default View getPreview(Context context) {
        return null;
    }

    OnTriggeredResult onTriggered(Expandable expandable);

    String pickerName();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public abstract class LockScreenState {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Hidden extends LockScreenState {
            public static final Hidden INSTANCE = new Hidden();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes2.dex */
        public final class Visible extends LockScreenState {
            private final ActivationState activationState;
            private final Icon icon;

            public Visible(Icon icon, ActivationState activationState) {
                this.icon = icon;
                this.activationState = activationState;
            }

            public final Icon component1() {
                return this.icon;
            }

            public final ActivationState component2() {
                return this.activationState;
            }

            public final Visible copy(Icon icon, ActivationState activationState) {
                return new Visible(icon, activationState);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Visible)) {
                    return false;
                }
                Visible visible = (Visible) obj;
                return Intrinsics.areEqual(this.icon, visible.icon) && Intrinsics.areEqual(this.activationState, visible.activationState);
            }

            public final ActivationState getActivationState() {
                return this.activationState;
            }

            public final Icon getIcon() {
                return this.icon;
            }

            public final int hashCode() {
                return this.activationState.hashCode() + (this.icon.hashCode() * 31);
            }

            public String toString() {
                return "Visible(icon=" + this.icon + ", activationState=" + this.activationState + ")";
            }

            public /* synthetic */ Visible(Icon icon) {
                this(icon, ActivationState.NotSupported.INSTANCE);
            }
        }
    }
}
