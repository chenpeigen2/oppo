package com.android.systemui.statusbar.data.repository;

import android.graphics.Rect;
import android.util.Log;
import android.view.InsetsFlags;
import android.view.ViewDebug;
import android.view.WindowInsets;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.internal.statusbar.LetterboxDetails;
import com.android.internal.view.AppearanceRegion;
import com.android.systemui.Dumpable;
import com.android.systemui.bluetooth.qsdialog.DeviceItem$$ExternalSyntheticOutline0;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.data.model.StatusBarMode;
import com.android.systemui.statusbar.layout.BoundsPair;
import com.android.systemui.statusbar.layout.LetterboxAppearance;
import com.android.systemui.statusbar.layout.LetterboxAppearanceCalculator;
import com.android.systemui.statusbar.layout.StatusBarBoundsProvider;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent;
import com.android.wm.shell.desktopmode.api.DesktopMode;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarModePerDisplayRepositoryImpl implements StatusBarModePerDisplayRepository, SystemUIDisplaySubcomponent.LifecycleListener, Dumpable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "StatusBarModePerDisplayRepository";
    private final MutableStateFlow _isTransientShown;
    private final MutableStateFlow _ongoingProcessRequiresStatusBarVisible;
    private final MutableStateFlow _originalStatusBarAttributes;
    private final MutableStateFlow _sampledAppearanceRegions;
    private final MutableStateFlow _statusBarBounds;
    private final Executor bgExecutor;
    private final CommandQueue commandQueue;
    private final StatusBarModePerDisplayRepositoryImpl$commandQueueCallback$1 commandQueueCallback;
    private final ConfigurationInteractor configurationInteractor;
    private final Optional<DesktopMode> desktopMode;
    private final DumpManager dumpManager;
    private final String dumpableName;
    private final StateFlow isInFullscreenMode;
    private final Flow isNightMode;
    public boolean isStarted;
    private final StateFlow isTransientShown;
    private final LetterboxAppearanceCalculator letterboxAppearanceCalculator;
    private final StateFlow modifiedStatusBarAttributes;
    private final StateFlow ongoingProcessRequiresStatusBarVisible;
    private final StateFlow statusBarAppearance;
    private StatusBarBoundsProvider statusBarBoundsProvider;
    private final StateFlow statusBarMode;
    private final Flow useOpaqueBackground;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class ModifiedStatusBarAttributes {
        public final int appearance;
        private final List<AppearanceRegion> appearanceRegions;
        public final boolean navbarColorManagedByIme;
        private final BoundsPair statusBarBounds;

        public ModifiedStatusBarAttributes(int i, List<? extends AppearanceRegion> list, boolean z, BoundsPair boundsPair) {
            this.appearance = i;
            this.appearanceRegions = list;
            this.navbarColorManagedByIme = z;
            this.statusBarBounds = boundsPair;
        }

        public final List<AppearanceRegion> component2() {
            return this.appearanceRegions;
        }

        public final BoundsPair component4() {
            return this.statusBarBounds;
        }

        public final ModifiedStatusBarAttributes copy(int i, List<? extends AppearanceRegion> list, boolean z, BoundsPair boundsPair) {
            return new ModifiedStatusBarAttributes(i, list, z, boundsPair);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ModifiedStatusBarAttributes)) {
                return false;
            }
            ModifiedStatusBarAttributes modifiedStatusBarAttributes = (ModifiedStatusBarAttributes) obj;
            return this.appearance == modifiedStatusBarAttributes.appearance && Intrinsics.areEqual(this.appearanceRegions, modifiedStatusBarAttributes.appearanceRegions) && this.navbarColorManagedByIme == modifiedStatusBarAttributes.navbarColorManagedByIme && Intrinsics.areEqual(this.statusBarBounds, modifiedStatusBarAttributes.statusBarBounds);
        }

        public final int getAppearance() {
            return this.appearance;
        }

        public final List<AppearanceRegion> getAppearanceRegions() {
            return this.appearanceRegions;
        }

        public final boolean getNavbarColorManagedByIme() {
            return this.navbarColorManagedByIme;
        }

        public final BoundsPair getStatusBarBounds() {
            return this.statusBarBounds;
        }

        public final int hashCode() {
            return this.statusBarBounds.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.appearance) * 31, 31, this.appearanceRegions), 31, this.navbarColorManagedByIme);
        }

        public String toString() {
            int i = this.appearance;
            return StringsKt__IndentKt.trimIndent("\n                ModifiedStatusBarAttributes(\n                    appearance=" + (i == 0 ? "NONE" : ViewDebug.flagsToString(InsetsFlags.class, "appearance", i)) + ",\n                    appearanceRegions=" + this.appearanceRegions + ",\n                    navbarColorManagedByIme=" + this.navbarColorManagedByIme + ",\n                    statusBarBounds=" + this.statusBarBounds + "\n                    )\n                    ");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StatusBarAttributes {
        public final int appearance;
        private final List<AppearanceRegion> appearanceRegions;
        private final List<LetterboxDetails> letterboxDetails;
        public final boolean navbarColorManagedByIme;
        public final int requestedVisibleTypes;

        public StatusBarAttributes(int i, List<? extends AppearanceRegion> list, boolean z, int i2, List<? extends LetterboxDetails> list2) {
            this.appearance = i;
            this.appearanceRegions = list;
            this.navbarColorManagedByIme = z;
            this.requestedVisibleTypes = i2;
            this.letterboxDetails = list2;
        }

        public final List<AppearanceRegion> component2() {
            return this.appearanceRegions;
        }

        public final List<LetterboxDetails> component5() {
            return this.letterboxDetails;
        }

        public final StatusBarAttributes copy(int i, List<? extends AppearanceRegion> list, boolean z, int i2, List<? extends LetterboxDetails> list2) {
            return new StatusBarAttributes(i, list, z, i2, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StatusBarAttributes)) {
                return false;
            }
            StatusBarAttributes statusBarAttributes = (StatusBarAttributes) obj;
            return this.appearance == statusBarAttributes.appearance && Intrinsics.areEqual(this.appearanceRegions, statusBarAttributes.appearanceRegions) && this.navbarColorManagedByIme == statusBarAttributes.navbarColorManagedByIme && this.requestedVisibleTypes == statusBarAttributes.requestedVisibleTypes && Intrinsics.areEqual(this.letterboxDetails, statusBarAttributes.letterboxDetails);
        }

        public final int getAppearance() {
            return this.appearance;
        }

        public final List<AppearanceRegion> getAppearanceRegions() {
            return this.appearanceRegions;
        }

        public final List<LetterboxDetails> getLetterboxDetails() {
            return this.letterboxDetails;
        }

        public final boolean getNavbarColorManagedByIme() {
            return this.navbarColorManagedByIme;
        }

        public final int getRequestedVisibleTypes() {
            return this.requestedVisibleTypes;
        }

        public final int hashCode() {
            return this.letterboxDetails.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.requestedVisibleTypes, ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.appearance) * 31, 31, this.appearanceRegions), 31, this.navbarColorManagedByIme), 31);
        }

        public String toString() {
            int i = this.appearance;
            String strFlagsToString = i == 0 ? "NONE" : ViewDebug.flagsToString(InsetsFlags.class, "appearance", i);
            List<AppearanceRegion> list = this.appearanceRegions;
            String strM = Bundler$$ExternalSyntheticOutline0.m("[", StringsKt__StringsJVMKt.replace(WindowInsets.Type.toString(this.requestedVisibleTypes), " ", ", ", false), "]");
            List<LetterboxDetails> list2 = this.letterboxDetails;
            StringBuilder sb = new StringBuilder("\n                StatusBarAttributes(\n                    appearance=");
            sb.append(strFlagsToString);
            sb.append(",\n                    appearanceRegions=");
            sb.append(list);
            sb.append(",\n                    navbarColorManagedByIme=");
            DeviceItem$$ExternalSyntheticOutline0.m(",\n                    requestedVisibleTypes=", strM, ",\n                    letterboxDetails=", sb, this.navbarColorManagedByIme);
            sb.append(list2);
            sb.append("\n                    )\n                    ");
            return StringsKt__IndentKt.trimIndent(sb.toString());
        }
    }

    public StatusBarModePerDisplayRepositoryImpl(CoroutineScope coroutineScope, int i, CommandQueue commandQueue, LetterboxAppearanceCalculator letterboxAppearanceCalculator, DumpManager dumpManager, Optional<DesktopMode> optional, Executor executor, ConfigurationInteractor configurationInteractor) {
        this.commandQueue = commandQueue;
        this.letterboxAppearanceCalculator = letterboxAppearanceCalculator;
        this.dumpManager = dumpManager;
        this.desktopMode = optional;
        this.bgExecutor = executor;
        this.configurationInteractor = configurationInteractor;
        Boolean bool = Boolean.FALSE;
        Flow flowFlowOf = FlowKt.flowOf(bool);
        this.useOpaqueBackground = flowFlowOf;
        Flow flowFlowOf2 = FlowKt.flowOf(bool);
        this.isNightMode = flowFlowOf2;
        StatusBarModePerDisplayRepositoryImpl$commandQueueCallback$1 statusBarModePerDisplayRepositoryImpl$commandQueueCallback$1 = new StatusBarModePerDisplayRepositoryImpl$commandQueueCallback$1();
        statusBarModePerDisplayRepositoryImpl$commandQueueCallback$1.this$0 = this;
        statusBarModePerDisplayRepositoryImpl$commandQueueCallback$1.$thisDisplayId = i;
        VarHandle.storeStoreFence();
        this.commandQueueCallback = statusBarModePerDisplayRepositoryImpl$commandQueueCallback$1;
        this.dumpableName = ActionsConstraints$$ExternalSyntheticOutline0.m(i, "StatusBarModePerDisplayRepository(displayId=", ")");
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isTransientShown = MutableStateFlow;
        this.isTransientShown = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this._originalStatusBarAttributes = MutableStateFlow2;
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(new BoundsPair(new Rect(), new Rect()));
        this._statusBarBounds = MutableStateFlow3;
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(bool);
        this._ongoingProcessRequiresStatusBarVisible = MutableStateFlow4;
        this.ongoingProcessRequiresStatusBarVisible = FlowKt.asStateFlow(MutableStateFlow4);
        MutableStateFlow MutableStateFlow5 = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
        this._sampledAppearanceRegions = MutableStateFlow5;
        StatusBarModePerDisplayRepositoryImpl$special$$inlined$map$2 statusBarModePerDisplayRepositoryImpl$special$$inlined$map$2 = new StatusBarModePerDisplayRepositoryImpl$special$$inlined$map$2(0);
        statusBarModePerDisplayRepositoryImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = MutableStateFlow2;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.isInFullscreenMode = FlowKt.stateIn(statusBarModePerDisplayRepositoryImpl$special$$inlined$map$2, coroutineScope, companion.getEagerly(), bool);
        StateFlow stateFlowStateIn = FlowKt.stateIn(FlowKt.combine(MutableStateFlow2, MutableStateFlow3, MutableStateFlow5, new StatusBarModePerDisplayRepositoryImpl$modifiedStatusBarAttributes$1(this, null)), coroutineScope, companion.getEagerly(), null);
        this.modifiedStatusBarAttributes = stateFlowStateIn;
        Flow[] flowArr = {stateFlowStateIn, isTransientShown(), isInFullscreenMode(), MutableStateFlow4, flowFlowOf, flowFlowOf2};
        StatusBarModePerDisplayRepositoryImpl$special$$inlined$combine$1 statusBarModePerDisplayRepositoryImpl$special$$inlined$combine$1 = new StatusBarModePerDisplayRepositoryImpl$special$$inlined$combine$1();
        statusBarModePerDisplayRepositoryImpl$special$$inlined$combine$1.$flows$inlined = flowArr;
        statusBarModePerDisplayRepositoryImpl$special$$inlined$combine$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.statusBarAppearance = FlowKt.stateIn(statusBarModePerDisplayRepositoryImpl$special$$inlined$combine$1, coroutineScope, companion.getEagerly(), null);
        StateFlow statusBarAppearance = getStatusBarAppearance();
        StatusBarModePerDisplayRepositoryImpl$special$$inlined$map$2 statusBarModePerDisplayRepositoryImpl$special$$inlined$map$22 = new StatusBarModePerDisplayRepositoryImpl$special$$inlined$map$2(1);
        statusBarModePerDisplayRepositoryImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = statusBarAppearance;
        VarHandle.storeStoreFence();
        this.statusBarMode = FlowKt.stateIn(statusBarModePerDisplayRepositoryImpl$special$$inlined$map$22, coroutineScope, companion.getEagerly(), StatusBarMode.TRANSPARENT);
    }

    public static final Pair access$modifyAppearanceIfNeeded(StatusBarModePerDisplayRepositoryImpl statusBarModePerDisplayRepositoryImpl, int i, List list, List list2, BoundsPair boundsPair) {
        statusBarModePerDisplayRepositoryImpl.getClass();
        if (list2.isEmpty()) {
            return new Pair(Integer.valueOf(i), list);
        }
        LetterboxAppearance letterboxAppearance = statusBarModePerDisplayRepositoryImpl.letterboxAppearanceCalculator.getLetterboxAppearance(i, list, list2, boundsPair);
        return new Pair(Integer.valueOf(letterboxAppearance.getAppearance()), letterboxAppearance.getAppearanceRegions());
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println(String.valueOf(this._originalStatusBarAttributes.getValue()));
        printWriter.println(String.valueOf(this.modifiedStatusBarAttributes.getValue()));
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("statusBarMode: ", getStatusBarMode().getValue(), printWriter);
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository
    public StateFlow getOngoingProcessRequiresStatusBarVisible() {
        return this.ongoingProcessRequiresStatusBarVisible;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository
    public StateFlow getStatusBarAppearance() {
        return this.statusBarAppearance;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository
    public StateFlow getStatusBarMode() {
        return this.statusBarMode;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository
    public StateFlow isInFullscreenMode() {
        return this.isInFullscreenMode;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository
    public StateFlow isTransientShown() {
        return this.isTransientShown;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository, com.android.systemui.statusbar.core.StatusBarInitializer.StatusBarViewLifecycleListener
    public /* bridge */ /* synthetic */ void onStatusBarViewDestroyed(HomeStatusBarComponent homeStatusBarComponent) {
        super.onStatusBarViewDestroyed(homeStatusBarComponent);
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository, com.android.systemui.statusbar.core.StatusBarInitializer.StatusBarViewLifecycleListener
    public void onStatusBarViewInitialized(HomeStatusBarComponent homeStatusBarComponent) {
        StatusBarBoundsProvider statusBarBoundsProvider;
        StatusBarBoundsProvider boundsProvider = homeStatusBarComponent.getBoundsProvider();
        this.statusBarBoundsProvider = boundsProvider;
        StatusBarModePerDisplayRepositoryImpl$onStatusBarViewInitialized$listener$1 statusBarModePerDisplayRepositoryImpl$onStatusBarViewInitialized$listener$1 = new StatusBarModePerDisplayRepositoryImpl$onStatusBarViewInitialized$listener$1();
        statusBarModePerDisplayRepositoryImpl$onStatusBarViewInitialized$listener$1.this$0 = this;
        VarHandle.storeStoreFence();
        if (boundsProvider != null) {
            boundsProvider.addChangeListener(statusBarModePerDisplayRepositoryImpl$onStatusBarViewInitialized$listener$1);
        }
        if (!this.isStarted || (statusBarBoundsProvider = this.statusBarBoundsProvider) == null) {
            return;
        }
        statusBarBoundsProvider.start();
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository
    public void setOngoingProcessRequiresStatusBarVisible(boolean z) {
        this._ongoingProcessRequiresStatusBarVisible.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository
    public void setSampledAppearanceRegions(List<? extends AppearanceRegion> list) {
        this._sampledAppearanceRegions.setValue(list);
    }

    public final void showTransient$1() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", "StatusBarModePerDisplayRepository-->showTransient");
        }
        this._isTransientShown.setValue(Boolean.TRUE);
    }

    @Override // com.android.systemui.display.dagger.SystemUIDisplaySubcomponent.LifecycleListener
    public final void start() {
        this.isStarted = true;
        StatusBarBoundsProvider statusBarBoundsProvider = this.statusBarBoundsProvider;
        if (statusBarBoundsProvider != null) {
            statusBarBoundsProvider.start();
        }
        this.commandQueue.addCallback((CommandQueue.Callbacks) this.commandQueueCallback);
        this.dumpManager.registerCriticalDumpable(this.dumpableName, this);
    }

    @Override // com.android.systemui.display.dagger.SystemUIDisplaySubcomponent.LifecycleListener
    public final void stop() {
        this.isStarted = false;
        StatusBarBoundsProvider statusBarBoundsProvider = this.statusBarBoundsProvider;
        if (statusBarBoundsProvider != null) {
            statusBarBoundsProvider.stop();
        }
        this.commandQueue.removeCallback((CommandQueue.Callbacks) this.commandQueueCallback);
        this.dumpManager.unregisterDumpable(this.dumpableName);
    }
}
