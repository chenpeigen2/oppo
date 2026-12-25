package com.android.systemui.shade;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.WindowManager;
import android.window.WindowContext;
import com.android.app.tracing.TrackGroupUtils;
import com.android.internal.util.EmergencyAffordanceManager;
import com.android.internal.util.ScreenshotHelper;
import com.android.systemui.CoreStartable;
import com.android.systemui.R;
import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.common.ui.ConfigurationStateImpl;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.common.ui.data.repository.ConfigurationRepositoryImpl;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.common.ui.view.ChoreographerUtils;
import com.android.systemui.common.ui.view.ChoreographerUtilsImpl;
import com.android.systemui.coroutines.TracingKt;
import com.android.systemui.display.data.repository.DisplayTypeRepository;
import com.android.systemui.display.data.repository.ShadeDisplayTypeRepository;
import com.android.systemui.display.domain.interactor.DisplayTypeInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import com.android.systemui.media.controls.domain.resume.MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0;
import com.android.systemui.shade.data.repository.MutableShadeDisplaysRepository;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepository;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.shade.domain.interactor.ShadeDisplaysDialogInteractor;
import com.android.systemui.statusbar.phone.ConfigurationControllerImpl;
import com.android.systemui.statusbar.phone.ConfigurationForwarder;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.ui.SystemBarUtilsState;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import com.android.systemui.utils.windowmanager.WindowManagerProviderImpl;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShadeDisplayAwareModule {
    public static final ShadeDisplayAwareModule INSTANCE = new ShadeDisplayAwareModule();

    public final EmergencyAffordanceManager emergencyAffordanceManager(Context context) {
        return new EmergencyAffordanceManager(context);
    }

    public final ChoreographerUtils provideChoreographerUtils() {
        return ChoreographerUtilsImpl.INSTANCE;
    }

    public final ConfigurationForwarder provideConfigurationForwarder(ConfigurationController configurationController) {
        return configurationController;
    }

    public final DisplayTypeInteractor provideDisplayTypeInteractor(DisplayTypeRepository displayTypeRepository) {
        return new DisplayTypeInteractor(displayTypeRepository);
    }

    public final MutableShadeDisplaysRepository provideMutableShadePositionRepository(ShadeDisplaysRepositoryImpl shadeDisplaysRepositoryImpl) {
        return shadeDisplaysRepositoryImpl;
    }

    public final ScreenshotHelper provideScreenshotHelper(Context context) {
        return new ScreenshotHelper(context);
    }

    public final ConfigurationInteractor provideShadeAwareConfigurationInteractor(ConfigurationRepository configurationRepository) {
        return new ConfigurationInteractorImpl(configurationRepository);
    }

    public final Bundle provideShadeContextBuildOptions() {
        return MediaResumeListener$getResumeAction$1$$ExternalSyntheticOutline0.m("android.window.WindowProvider.reparentToDefaultDisplayWithDisplayRemoval", true);
    }

    public final ShadeDialogContextInteractor provideShadeDialogContextInteractor(ShadeDialogContextInteractorImpl shadeDialogContextInteractorImpl) {
        return shadeDialogContextInteractorImpl;
    }

    public final CoreStartable provideShadeDialogContextInteractorCoreStartable(ShadeDialogContextInteractorImpl shadeDialogContextInteractorImpl) {
        return shadeDialogContextInteractorImpl;
    }

    public final ConfigurationRepository provideShadeDisplayAwareConfigurationRepository(ConfigurationRepositoryImpl.Factory factory, ConfigurationController configurationController, Context context) {
        return factory.create(context, configurationController);
    }

    public final ConfigurationState provideShadeDisplayAwareConfigurationState(ConfigurationStateImpl.Factory factory, ConfigurationController configurationController, Context context) {
        return factory.create(context, configurationController);
    }

    public final Context provideShadeDisplayAwareContext(Context context, Bundle bundle) {
        Context contextCreateWindowContext = context.createWindowContext(context.getDisplay(), 2040, bundle);
        contextCreateWindowContext.setTheme(R.style.Theme_SystemUI);
        return contextCreateWindowContext;
    }

    public final CoroutineScope provideShadeDisplayAwareCoroutineScope(CoroutineContext coroutineContext) {
        return CoroutineScopeKt.CoroutineScope(coroutineContext.plus(TracingKt.newTracingContext("ShadeDisplayMainScope")));
    }

    public final Resources provideShadeDisplayAwareResources(Context context) {
        return context.getResources();
    }

    public final WindowContext provideShadeDisplayAwareWindowContext(Context context) {
        WindowContext windowContext = context instanceof WindowContext ? (WindowContext) context : null;
        if (windowContext != null) {
            return windowContext;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("ShadeDisplayAware context must be a window context to allow window reparenting.");
        return null;
    }

    public final CoreStartable provideShadeDisplayDialogInteractor(ShadeDisplaysDialogInteractor shadeDisplaysDialogInteractor) {
        return shadeDisplaysDialogInteractor;
    }

    public final LogBuffer provideShadeDisplayLogLogBuffer(LogBufferFactory logBufferFactory) {
        return LogBufferFactory.create$default(logBufferFactory, "ShadeDisplayLog", 400, false, TrackGroupUtils.trackGroup(ShadeStateTraceLogger.TRACK_GROUP_NAME, "ShadeDisplayLog"), 4);
    }

    public final DisplayTypeRepository provideShadeDisplayTypeRepository(ShadeDisplayTypeRepository shadeDisplayTypeRepository) {
        return shadeDisplayTypeRepository;
    }

    public final boolean provideShadeOnDefaultDisplayWhenLocked() {
        return true;
    }

    public final ShadeDisplaysRepository provideShadePositionRepository(MutableShadeDisplaysRepository mutableShadeDisplaysRepository) {
        return mutableShadeDisplaysRepository;
    }

    public final CoreStartable provideShadePrimaryDisplayCommand(ShadePrimaryDisplayCommand shadePrimaryDisplayCommand) {
        return shadePrimaryDisplayCommand;
    }

    public final ConfigurationController provideShadeWindowConfigurationController(Context context, ConfigurationControllerImpl.Factory factory) {
        return factory.create(context);
    }

    public final WindowManager.LayoutParams provideShadeWindowLayoutParams(Context context) {
        return ShadeWindowLayoutParams.INSTANCE.create(context);
    }

    public final WindowManager provideShadeWindowManager(Context context, WindowManagerProvider windowManagerProvider) {
        return ((WindowManagerProviderImpl) windowManagerProvider).getWindowManager(context);
    }

    public final LayoutInflater providesDisplayAwareLayoutInflater(Context context) {
        return LayoutInflater.from(context);
    }

    public final SystemBarUtilsState shadeDisplayAwareSystemBarUtilsState(Context context, ConfigurationController configurationController, SystemBarUtilsState.Factory factory) {
        return factory.create(context, configurationController);
    }
}
