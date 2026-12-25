package com.android.systemui.controls.ui;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.RemoteException;
import android.service.dreams.IDreamManager;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import com.android.settingslib.oplus.IntentUtils;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.controls.management.ControlsAnimations;
import com.android.systemui.controls.management.ControlsManagementActivity;
import com.android.systemui.controls.management.ControlsManagementActivityKt;
import com.android.systemui.controls.settings.ControlsSettingsDialogManager;
import com.android.systemui.controls.settings.ControlsSettingsDialogManagerImpl;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ControlsActivity extends ComponentActivity implements ControlsManagementActivity {
    private final BroadcastDispatcher broadcastDispatcher;
    public ControlsActivity$initBroadcastReceiver$1 broadcastReceiver;
    private final ControlsSettingsDialogManager controlsSettingsDialogManager;
    private final IDreamManager dreamManager;
    private final FeatureFlags featureFlags;
    private final KeyguardStateController keyguardStateController;
    private final Configuration lastConfiguration = new Configuration();
    public boolean mExitToDream;
    public ViewGroup parent;
    private final ControlsUiController uiController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ControlsActivity$onStart$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ControlsActivity this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.finishOrReturnToDream();
                    break;
                default:
                    this.this$0.finishOrReturnToDream();
                    break;
            }
        }
    }

    /* renamed from: $r8$lambda$IVDxkY8Xkghf6ICOQf-lmqsVYxk, reason: not valid java name */
    public static Unit m5688$r8$lambda$IVDxkY8Xkghf6ICOQflmqsVYxk(ControlsActivity controlsActivity) {
        ControlsUiController controlsUiController = controlsActivity.uiController;
        ViewGroup viewGroup = controlsActivity.parent;
        if (viewGroup == null) {
            viewGroup = null;
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(1);
        anonymousClass2.this$0 = controlsActivity;
        VarHandle.storeStoreFence();
        controlsUiController.show(viewGroup, anonymousClass2, controlsActivity);
        return Unit.INSTANCE;
    }

    public ControlsActivity(ControlsUiController controlsUiController, BroadcastDispatcher broadcastDispatcher, IDreamManager iDreamManager, FeatureFlags featureFlags, ControlsSettingsDialogManager controlsSettingsDialogManager, KeyguardStateController keyguardStateController) {
        this.uiController = controlsUiController;
        this.broadcastDispatcher = broadcastDispatcher;
        this.dreamManager = iDreamManager;
        this.featureFlags = featureFlags;
        this.controlsSettingsDialogManager = controlsSettingsDialogManager;
        this.keyguardStateController = keyguardStateController;
    }

    public final void finishOrReturnToDream() {
        if (this.mExitToDream) {
            try {
                this.mExitToDream = false;
                this.dreamManager.dream();
                return;
            } catch (RemoteException unused) {
            }
        }
        finish();
    }

    @Override // com.android.systemui.controls.management.ControlsManagementActivity
    public Activity getActivity() {
        return this;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        finishOrReturnToDream();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        if ((this.lastConfiguration.diff(configuration) & 3200) != 0) {
            ((ControlsUiControllerImpl) this.uiController).onSizeChange();
        }
        this.lastConfiguration.setTo(configuration);
    }

    /* JADX WARN: Type inference failed for: r8v8, types: [com.android.systemui.controls.ui.ControlsActivity$initBroadcastReceiver$1] */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.lastConfiguration.setTo(getResources().getConfiguration());
        getWindow().addPrivateFlags(536870912);
        setContentView(R.layout.controls_fullscreen);
        ControlsManagementActivityKt.applyInsets(this, R.id.control_detail_root);
        getLifecycle().addObserver(ControlsAnimations.INSTANCE.observerForAnimations((ViewGroup) requireViewById(R.id.control_detail_root), getWindow(), getIntent(), false));
        this.broadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.controls.ui.ControlsActivity$initBroadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                String action = intent.getAction();
                if (Intrinsics.areEqual(action, "android.intent.action.SCREEN_OFF") || Intrinsics.areEqual(action, "android.intent.action.DREAMING_STARTED")) {
                    this.this$0.finish();
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.DREAMING_STARTED");
        BroadcastDispatcher broadcastDispatcher = this.broadcastDispatcher;
        ControlsActivity$initBroadcastReceiver$1 controlsActivity$initBroadcastReceiver$1 = this.broadcastReceiver;
        if (controlsActivity$initBroadcastReceiver$1 == null) {
            controlsActivity$initBroadcastReceiver$1 = null;
        }
        BroadcastDispatcher.registerReceiver$default(broadcastDispatcher, controlsActivity$initBroadcastReceiver$1, intentFilter, null, null, 0, 60);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        BroadcastDispatcher broadcastDispatcher = this.broadcastDispatcher;
        ControlsActivity$initBroadcastReceiver$1 controlsActivity$initBroadcastReceiver$1 = this.broadcastReceiver;
        if (controlsActivity$initBroadcastReceiver$1 == null) {
            controlsActivity$initBroadcastReceiver$1 = null;
        }
        broadcastDispatcher.unregisterReceiver(controlsActivity$initBroadcastReceiver$1);
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.mExitToDream = IntentUtils.getBooleanExtra("extra_exit_to_dream", getIntent(), false);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        ViewGroup viewGroup = (ViewGroup) requireViewById(R.id.control_detail_root);
        this.parent = viewGroup;
        if (viewGroup == null) {
            viewGroup = null;
        }
        viewGroup.setAlpha(0.0f);
        if (this.keyguardStateController.isUnlocked()) {
            ControlsUiController controlsUiController = this.uiController;
            ViewGroup viewGroup2 = this.parent;
            if (viewGroup2 == null) {
                viewGroup2 = null;
            }
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            controlsUiController.show(viewGroup2, anonymousClass2, this);
        } else {
            ControlsSettingsDialogManager controlsSettingsDialogManager = this.controlsSettingsDialogManager;
            ControlsActivity$$ExternalSyntheticLambda0 controlsActivity$$ExternalSyntheticLambda0 = new ControlsActivity$$ExternalSyntheticLambda0();
            controlsActivity$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            controlsSettingsDialogManager.maybeShowDialog(this, controlsActivity$$ExternalSyntheticLambda0);
        }
        ControlsAnimations controlsAnimations = ControlsAnimations.INSTANCE;
        ViewGroup viewGroup3 = this.parent;
        controlsAnimations.enterAnimation(viewGroup3 != null ? viewGroup3 : null).start();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        this.mExitToDream = false;
        ControlsUiController controlsUiController = this.uiController;
        ViewGroup viewGroup = this.parent;
        if (viewGroup == null) {
            viewGroup = null;
        }
        controlsUiController.hide(viewGroup);
        ((ControlsSettingsDialogManagerImpl) this.controlsSettingsDialogManager).closeDialog();
    }
}
