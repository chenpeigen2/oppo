package com.oplus.systemui.keyguard.data.quickaffordance;

import android.content.Context;
import android.content.Intent;
import android.content.OplusBaseIntentAddon;
import android.view.View;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import com.android.systemui.animation.Expandable;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.keyguard.shared.quickaffordance.ActivationState;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplus.systemui.keyguard.data.quickaffordance.snapchat.SnapchatAppData;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusSnapchatAffordanceConfig extends OplusStartButtonAffordanceConfig {
    public static final Companion Companion = new Companion();
    private static final String KEY_FROM_SHORTCUT = "oplus_is_from_shortcut";
    private static final String PKG_SNAPCHAT = "com.snapchat.android";
    private static final String TAG = "OplusSnapchatAffordanceConfig";
    private final Flow lockScreenState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public abstract class SnapchatState {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Hide extends SnapchatState {
            public static final Hide INSTANCE = new Hide();

            @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusSnapchatAffordanceConfig.SnapchatState
            public KeyguardQuickAffordanceConfig.LockScreenState toLockScreenState() {
                return KeyguardQuickAffordanceConfig.LockScreenState.Hidden.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Show extends SnapchatState {
            public static final Show INSTANCE = new Show();

            @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusSnapchatAffordanceConfig.SnapchatState
            public KeyguardQuickAffordanceConfig.LockScreenState toLockScreenState() {
                return new KeyguardQuickAffordanceConfig.LockScreenState.Visible(new Icon.Resource(R.drawable.affordance_snapchat_new, new ContentDescription.Resource(R.string.snapchat_display_name)), ActivationState.Inactive.INSTANCE);
            }
        }

        public abstract KeyguardQuickAffordanceConfig.LockScreenState toLockScreenState();
    }

    public OplusSnapchatAffordanceConfig(Context context) {
        super(context);
        this.lockScreenState = FlowConflatedKt.conflatedCallbackFlow(new OplusSnapchatAffordanceConfig$lockScreenState$1(this, context, null));
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String getKey() {
        return "snapchat";
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public Flow getLockScreenState() {
        return this.lockScreenState;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ boolean getOnTriggeredWithKeyguardExit() {
        return super.getOnTriggeredWithKeyguardExit();
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public int getPickerIconResourceId() {
        return R.drawable.affordance_snapchat_new;
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ Object getPickerScreenState(Continuation continuation) {
        return super.getPickerScreenState(continuation);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public /* bridge */ /* synthetic */ View getPreview(Context context) {
        return super.getPreview(context);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable expandable) {
        Context currentUserContext = MultiUserContentHelper.Companion.getCurrentUserContext(getContext());
        SnapchatAppData snapchatAppData = SnapchatAppData.INSTANCE;
        if (currentUserContext == null) {
            currentUserContext = getContext();
        }
        Intent intent = new Intent(((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class)).isUnlocked() ? snapchatAppData.getUnlockStartAction() : snapchatAppData.getLockStartAction()).setPackage(snapchatAppData.getValidPkgName(currentUserContext));
        intent.putExtra(KEY_FROM_SHORTCUT, true);
        OplusBaseIntentAddon.addOplusFlags(intent, 2048);
        return new KeyguardQuickAffordanceConfig.OnTriggeredResult.StartActivity(intent, true);
    }

    @Override // com.oplus.systemui.keyguard.data.quickaffordance.OplusStartButtonAffordanceConfig, com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public String pickerName() {
        return getContext().getString(R.string.snapchat_display_name);
    }
}
