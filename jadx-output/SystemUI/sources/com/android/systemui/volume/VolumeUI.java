package com.android.systemui.volume;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.Log;
import com.android.settingslib.volume.data.repository.AudioRepository;
import com.android.systemui.CoreStartable;
import com.android.systemui.R;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.volume.domain.interactor.AudioSharingInteractor;
import com.android.systemui.volume.shared.VolumeLogger;
import com.android.systemui.volume.ui.navigation.VolumeNavigator;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class VolumeUI implements CoreStartable, ConfigurationController.ConfigurationListener {
    public static final boolean LOGD = Log.isLoggable("VolumeUI", 3);
    public final AudioSharingInteractor mAudioSharingInteractor;
    public final Context mContext;
    public boolean mEnabled;
    public final JavaAdapter mJavaAdapter;
    public final VolumeDialogComponent mVolumeComponent;
    public final VolumeLogger mVolumeLogger;
    public final VolumeNavigator mVolumeNavigator;

    public VolumeUI(Context context, VolumeDialogComponent volumeDialogComponent, AudioRepository audioRepository, AudioSharingInteractor audioSharingInteractor, JavaAdapter javaAdapter, VolumeLogger volumeLogger, VolumeNavigator volumeNavigator) {
        this.mContext = context;
        this.mVolumeComponent = volumeDialogComponent;
        this.mAudioSharingInteractor = audioSharingInteractor;
        this.mJavaAdapter = javaAdapter;
        this.mVolumeLogger = volumeLogger;
        this.mVolumeNavigator = volumeNavigator;
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.print("mEnabled=");
        printWriter.println(this.mEnabled);
        if (this.mEnabled) {
            this.mVolumeComponent.getClass();
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        if (this.mEnabled) {
            VolumeDialogComponent volumeDialogComponent = this.mVolumeComponent;
            if (volumeDialogComponent.mConfigChanges.applyNewConfig(volumeDialogComponent.mContext.getResources())) {
                volumeDialogComponent.mController.mCallbacks.onConfigurationChanged();
            }
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() throws Resources.NotFoundException {
        boolean z = this.mContext.getResources().getBoolean(R.bool.enable_volume_ui);
        boolean z2 = this.mContext.getResources().getBoolean(R.bool.enable_safety_warning);
        boolean z3 = z || z2;
        this.mEnabled = z3;
        if (z3) {
            this.mVolumeNavigator.start();
            VolumeDialogComponent volumeDialogComponent = this.mVolumeComponent;
            VolumeDialogControllerImpl volumeDialogControllerImpl = volumeDialogComponent.mController;
            volumeDialogControllerImpl.mShowVolumeDialog = z;
            volumeDialogControllerImpl.mShowSafetyWarning = z2;
            if (LOGD) {
                Log.d("VolumeUI", "Registering default volume controller");
            }
            VolumeDialogControllerImpl volumeDialogControllerImpl2 = volumeDialogComponent.mController;
            volumeDialogControllerImpl2.mVolumeControllerAdapter.collectToController(volumeDialogControllerImpl2.mVolumeController);
            volumeDialogControllerImpl2.setVolumePolicy(volumeDialogControllerImpl2.mVolumePolicy);
            try {
                volumeDialogControllerImpl2.mMediaSessions.init();
            } catch (SecurityException e) {
                Log.w(VolumeDialogControllerImpl.TAG, "No access to media sessions", e);
            }
            VolumeDialogControllerImpl$$ExternalSyntheticLambda4 volumeDialogControllerImpl$$ExternalSyntheticLambda4 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda4(1);
            volumeDialogControllerImpl$$ExternalSyntheticLambda4.f$0 = volumeDialogControllerImpl2;
            VarHandle.storeStoreFence();
            JavaAdapter javaAdapter = volumeDialogControllerImpl2.mJavaAdapter;
            AudioSharingInteractor audioSharingInteractor = volumeDialogControllerImpl2.mAudioSharingInteractor;
            Objects.requireNonNull(audioSharingInteractor);
            VolumeDialogControllerImpl$$ExternalSyntheticLambda2 volumeDialogControllerImpl$$ExternalSyntheticLambda2 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda2();
            volumeDialogControllerImpl$$ExternalSyntheticLambda2.f$0 = audioSharingInteractor;
            VarHandle.storeStoreFence();
            Context context = volumeDialogControllerImpl2.mContext;
            VolumeDialogControllerImpl$$ExternalSyntheticLambda4 volumeDialogControllerImpl$$ExternalSyntheticLambda42 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda4(2);
            volumeDialogControllerImpl$$ExternalSyntheticLambda42.f$0 = volumeDialogControllerImpl2;
            VarHandle.storeStoreFence();
            javaAdapter.callSuspend(volumeDialogControllerImpl$$ExternalSyntheticLambda2, context, volumeDialogControllerImpl$$ExternalSyntheticLambda42, volumeDialogControllerImpl$$ExternalSyntheticLambda4, volumeDialogControllerImpl$$ExternalSyntheticLambda4);
            VolumeUI$$ExternalSyntheticLambda0 volumeUI$$ExternalSyntheticLambda0 = new VolumeUI$$ExternalSyntheticLambda0(0);
            volumeUI$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            AudioSharingInteractor audioSharingInteractor2 = this.mAudioSharingInteractor;
            Objects.requireNonNull(audioSharingInteractor2);
            VolumeDialogControllerImpl$$ExternalSyntheticLambda2 volumeDialogControllerImpl$$ExternalSyntheticLambda22 = new VolumeDialogControllerImpl$$ExternalSyntheticLambda2();
            volumeDialogControllerImpl$$ExternalSyntheticLambda22.f$0 = audioSharingInteractor2;
            VarHandle.storeStoreFence();
            Context context2 = this.mContext;
            VolumeUI$$ExternalSyntheticLambda0 volumeUI$$ExternalSyntheticLambda02 = new VolumeUI$$ExternalSyntheticLambda0(1);
            volumeUI$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            this.mJavaAdapter.callSuspend(volumeDialogControllerImpl$$ExternalSyntheticLambda22, context2, volumeUI$$ExternalSyntheticLambda02, volumeUI$$ExternalSyntheticLambda0, volumeUI$$ExternalSyntheticLambda0);
        }
    }
}
