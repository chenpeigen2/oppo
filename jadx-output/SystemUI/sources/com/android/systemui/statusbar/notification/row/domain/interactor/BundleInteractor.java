package com.android.systemui.statusbar.notification.row.domain.interactor;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.R;
import com.android.systemui.notifications.content.icon.AppIconProvider;
import com.android.systemui.notifications.ui.composable.row.BundleHeader$Scenes;
import com.android.systemui.statusbar.notification.row.data.model.AppData;
import com.android.systemui.statusbar.notification.row.data.repository.BundleRepository;
import com.android.systemui.util.PluralMessageFormaterKt;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BundleInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BundleInteractor";
    private final AppIconProvider appIconProvider;
    private final CoroutineDispatcher backgroundDispatcher;
    private CoroutineScope composeScope;
    private final Context context;
    private final Flow previewIcons;
    private final BundleRepository repository;
    private final String summaryText;
    private final SystemClock systemClock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    public BundleInteractor(BundleRepository bundleRepository, AppIconProvider appIconProvider, Context context, CoroutineDispatcher coroutineDispatcher, SystemClock systemClock) {
        this.repository = bundleRepository;
        this.appIconProvider = appIconProvider;
        this.context = context;
        this.backgroundDispatcher = coroutineDispatcher;
        this.systemClock = systemClock;
        this.summaryText = bundleRepository.getSummaryText();
        MutableStateFlow appDataList = bundleRepository.getAppDataList();
        BundleInteractor$$ExternalSyntheticLambda0 bundleInteractor$$ExternalSyntheticLambda0 = new BundleInteractor$$ExternalSyntheticLambda0();
        bundleInteractor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.previewIcons = LatestConflatedKt.mapLatestConflated(FlowKt.combine(appDataList, SnapshotStateKt.snapshotFlow(bundleInteractor$$ExternalSyntheticLambda0), new BundleInteractor$previewIcons$2(this, null)), new BundleInteractor$previewIcons$3(this, null));
    }

    public static final Drawable access$fetchAppIcon(BundleInteractor bundleInteractor, AppData appData) {
        bundleInteractor.getClass();
        try {
            return bundleInteractor.appIconProvider.getOrFetchAppIcon(appData.getPackageName(), appData.getUser(), "bundle:" + bundleInteractor.repository.getBundleType());
        } catch (PackageManager.NameNotFoundException e) {
            Log.w(TAG, "Failed to load app icon for " + appData.getPackageName(), e);
            return null;
        }
    }

    public final int getBundleIcon() {
        return this.repository.getBundleIcon();
    }

    public final CoroutineScope getComposeScope() {
        return this.composeScope;
    }

    public final String getHeaderContentDescription() {
        return this.context.getResources().getString(R.string.notification_bundle_header_joined_description, this.context.getResources().getString(getTitleText()), getNumberOfChildrenContentDescription());
    }

    public final Integer getNumberOfChildren() {
        return this.repository.getNumberOfChildren();
    }

    public final String getNumberOfChildrenContentDescription() {
        Resources resources = this.context.getResources();
        Integer numberOfChildren = getNumberOfChildren();
        return PluralMessageFormaterKt.icuMessageFormat(resources, R.string.notification_bundle_header_counter, numberOfChildren != null ? numberOfChildren.intValue() : 0);
    }

    public final Flow getPreviewIcons() {
        return this.previewIcons;
    }

    public final MutableSceneTransitionLayoutState getState() {
        return this.repository.getState();
    }

    public final String getSummaryText() {
        return this.summaryText;
    }

    public final int getTitleText() {
        return this.repository.getTitleText();
    }

    public final void setComposeScope(CoroutineScope coroutineScope) {
        this.composeScope = coroutineScope;
    }

    public final void setExpansionState(boolean z) {
        MutableSceneTransitionLayoutState state = getState();
        if (state != null) {
            BundleHeader$Scenes bundleHeader$Scenes = BundleHeader$Scenes.INSTANCE;
            SceneKey expanded = z ? bundleHeader$Scenes.getExpanded() : bundleHeader$Scenes.getCollapsed();
            CoroutineScope coroutineScope = this.composeScope;
            coroutineScope.getClass();
            MutableSceneTransitionLayoutState.setTargetScene$default(state, expanded, coroutineScope, 4);
        }
        if (z) {
            return;
        }
        BundleRepository bundleRepository = this.repository;
        ((SystemClockImpl) this.systemClock).getClass();
        bundleRepository.setLastCollapseTime(android.os.SystemClock.uptimeMillis());
    }

    public final void setState(MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState) {
        this.repository.setState(mutableSceneTransitionLayoutState);
    }

    public final void setTargetScene(SceneKey sceneKey) {
        MutableSceneTransitionLayoutState state = getState();
        if (state != null) {
            CoroutineScope coroutineScope = this.composeScope;
            coroutineScope.getClass();
            MutableSceneTransitionLayoutState.setTargetScene$default(state, sceneKey, coroutineScope, 4);
        }
        if (Intrinsics.areEqual(sceneKey, BundleHeader$Scenes.INSTANCE.getCollapsed())) {
            BundleRepository bundleRepository = this.repository;
            ((SystemClockImpl) this.systemClock).getClass();
            bundleRepository.setLastCollapseTime(android.os.SystemClock.uptimeMillis());
        }
    }
}
