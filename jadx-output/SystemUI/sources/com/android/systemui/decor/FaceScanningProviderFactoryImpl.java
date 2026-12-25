package com.android.systemui.decor;

import android.content.Context;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.DisplayInfo;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.data.repository.FacePropertyRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.log.ScreenDecorationsLogger;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class FaceScanningProviderFactoryImpl implements FaceScanningProviderFactory {
    private final AuthController authController;
    private final Context context;
    private final Display display;
    private final DisplayInfo displayInfo = new DisplayInfo();
    private final FacePropertyRepository facePropertyRepository;
    private final KeyguardInteractor keyguardInteractor;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final ScreenDecorationsLogger logger;
    private final Executor mainExecutor;
    private final ShadeInteractor shadeInteractor;
    private final StatusBarStateController statusBarStateController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Creator {
        FaceScanningProviderFactoryImpl create(Context context);
    }

    public FaceScanningProviderFactoryImpl(AuthController authController, Context context, StatusBarStateController statusBarStateController, KeyguardUpdateMonitor keyguardUpdateMonitor, Executor executor, ScreenDecorationsLogger screenDecorationsLogger, FacePropertyRepository facePropertyRepository, KeyguardInteractor keyguardInteractor, ShadeInteractor shadeInteractor) {
        this.authController = authController;
        this.context = context;
        this.statusBarStateController = statusBarStateController;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mainExecutor = executor;
        this.logger = screenDecorationsLogger;
        this.facePropertyRepository = facePropertyRepository;
        this.keyguardInteractor = keyguardInteractor;
        this.shadeInteractor = shadeInteractor;
        this.display = context.getDisplay();
    }

    public final boolean canShowFaceScanningAnim() {
        return getHasProviders() && this.keyguardUpdateMonitor.isFaceEnabledAndEnrolled();
    }

    @Override // com.android.systemui.decor.FaceScanningProviderFactory, com.android.systemui.decor.DecorProviderFactory
    public boolean getHasProviders() {
        return false;
    }

    @Override // com.android.systemui.decor.FaceScanningProviderFactory, com.android.systemui.decor.DecorProviderFactory
    public List<DecorProvider> getProviders() {
        List<Integer> boundBaseOnCurrentRotation;
        if (!getHasProviders()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        DisplayCutout displayCutout = this.displayInfo.displayCutout;
        if (displayCutout != null && (boundBaseOnCurrentRotation = FaceScanningProviderFactoryKt.getBoundBaseOnCurrentRotation(displayCutout)) != null) {
            Iterator<Integer> it = boundBaseOnCurrentRotation.iterator();
            while (it.hasNext()) {
                arrayList.add(new FaceScanningOverlayProviderImpl(FaceScanningProviderFactoryKt.baseOnRotation0(it.next().intValue(), this.displayInfo.rotation), this.authController, this.statusBarStateController, this.keyguardUpdateMonitor, this.mainExecutor, this.logger, this.facePropertyRepository, this.keyguardInteractor, this.shadeInteractor));
            }
        }
        return arrayList;
    }

    public final boolean shouldShowFaceScanningAnim() {
        if (canShowFaceScanningAnim()) {
            return this.keyguardUpdateMonitor.isFaceAuthOrDetectionRunning() || this.authController.isShowing();
        }
        return false;
    }
}
