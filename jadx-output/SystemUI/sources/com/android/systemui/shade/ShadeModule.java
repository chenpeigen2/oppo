package com.android.systemui.shade;

import android.os.UserHandle;
import com.android.systemui.brightness.domain.interactor.BrightnessMirrorShowingInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogBufferFactory;
import com.android.systemui.shade.domain.interactor.BaseShadeInteractor;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.shade.domain.interactor.ShadeAnimationInteractor;
import com.android.systemui.shade.domain.interactor.ShadeBackActionInteractor;
import com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class ShadeModule {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final BaseShadeInteractor provideBaseShadeInteractor(Provider provider, Provider provider2) {
            Object obj = provider2.get();
            obj.getClass();
            return (BaseShadeInteractor) obj;
        }

        public final PanelExpansionInteractor providePanelExpansionInteractor(Provider provider, Provider provider2) {
            Object obj = provider2.get();
            obj.getClass();
            return (PanelExpansionInteractor) obj;
        }

        public final QuickSettingsController provideQuickSettingsController(Provider provider, Provider provider2) {
            Object obj = provider2.get();
            obj.getClass();
            return (QuickSettingsController) obj;
        }

        public final ShadeAnimationInteractor provideShadeAnimationInteractor(Provider provider, Provider provider2) {
            Object obj = provider2.get();
            obj.getClass();
            return (ShadeAnimationInteractor) obj;
        }

        public final ShadeBackActionInteractor provideShadeBackActionInteractor(Provider provider, Provider provider2) {
            Object obj = provider2.get();
            obj.getClass();
            return (ShadeBackActionInteractor) obj;
        }

        public final LogBuffer provideShadeCarrierLog(LogBufferFactory logBufferFactory) {
            return LogBufferFactory.create$default(logBufferFactory, "ShadeCarrierGroupControllerLog", 400, false, null, 28);
        }

        public final ShadeController provideShadeController(Provider provider, Provider provider2) {
            Object obj = provider2.get();
            obj.getClass();
            return (ShadeController) obj;
        }

        public final ShadeLockscreenInteractor provideShadeLockscreenInteractor(Provider provider, Provider provider2) {
            Object obj = provider2.get();
            obj.getClass();
            return (ShadeLockscreenInteractor) obj;
        }

        public final BrightnessMirrorShowingInteractor providesBrightnessMirrorInteractor(Provider provider, Provider provider2) {
            if (UserHandle.myUserId() != 0) {
                Object obj = provider.get();
                obj.getClass();
                return (BrightnessMirrorShowingInteractor) obj;
            }
            Object obj2 = provider2.get();
            obj2.getClass();
            return (BrightnessMirrorShowingInteractor) obj2;
        }
    }
}
