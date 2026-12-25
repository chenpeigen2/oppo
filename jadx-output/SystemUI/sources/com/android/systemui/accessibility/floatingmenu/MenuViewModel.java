package com.android.systemui.accessibility.floatingmenu;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.android.internal.accessibility.dialog.AccessibilityTargetHelper;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.Prefs;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MenuViewModel {
    public MutableLiveData mDockTooltipData;
    public MutableLiveData mFadeEffectInfoData;
    public MutableLiveData mHearingDeviceStatusData;
    public MediatorLiveData mHearingDeviceTargetIndex;
    public MenuInfoRepository mInfoRepository;
    public MediatorLiveData mIsGuardedScene;
    public MenuPosition mLastMenuPosition;
    public MediatorLiveData mMenuTargets;
    public MutableLiveData mMigrationTooltipData;
    public MoreOptionsTarget mMoreOptionsTarget;
    public MutableLiveData mMoveToTuckedData;
    public MutableLiveData mOriginalTargets;
    public MutableLiveData mPercentagePositionData;
    public MutableLiveData mPositionData;
    public MutableLiveData mSizeTypeData;

    public LiveData getDockTooltipVisibilityData() {
        MenuInfoRepository menuInfoRepository = this.mInfoRepository;
        MutableLiveData mutableLiveData = this.mDockTooltipData;
        Objects.requireNonNull(mutableLiveData);
        mutableLiveData.setValue(Boolean.valueOf(Prefs.getBoolean(menuInfoRepository.mCurrentUserContext, "HasSeenAccessibilityFloatingMenuDockTooltip", false)));
        return mutableLiveData;
    }

    public LiveData getFadeEffectInfoData() {
        MenuInfoRepository menuInfoRepository = this.mInfoRepository;
        MutableLiveData mutableLiveData = this.mFadeEffectInfoData;
        Objects.requireNonNull(mutableLiveData);
        MenuViewModel$$ExternalSyntheticLambda2 menuViewModel$$ExternalSyntheticLambda2 = new MenuViewModel$$ExternalSyntheticLambda2(2);
        menuViewModel$$ExternalSyntheticLambda2.f$0 = mutableLiveData;
        VarHandle.storeStoreFence();
        menuInfoRepository.loadMenuFadeEffectInfo(menuViewModel$$ExternalSyntheticLambda2);
        return mutableLiveData;
    }

    public LiveData getHearingDeviceStatusData() {
        return this.mHearingDeviceStatusData;
    }

    public LiveData getHearingDeviceTargetIndexData() {
        return this.mHearingDeviceTargetIndex;
    }

    public MenuPosition getMenuPosition() {
        return this.mLastMenuPosition;
    }

    public LiveData getMigrationTooltipVisibilityData() {
        MenuInfoRepository menuInfoRepository = this.mInfoRepository;
        MutableLiveData mutableLiveData = this.mMigrationTooltipData;
        Objects.requireNonNull(mutableLiveData);
        mutableLiveData.setValue(Boolean.valueOf(menuInfoRepository.mSecureSettings.getIntForUser("accessibility_floating_menu_migration_tooltip_prompt", 0, -2) == 1));
        return mutableLiveData;
    }

    public LiveData getMoveToTuckedData() {
        MenuInfoRepository menuInfoRepository = this.mInfoRepository;
        MutableLiveData mutableLiveData = this.mMoveToTuckedData;
        Objects.requireNonNull(mutableLiveData);
        mutableLiveData.setValue(Boolean.valueOf(Prefs.getBoolean(menuInfoRepository.mCurrentUserContext, "HasAccessibilityFloatingMenuTucked", false)));
        return mutableLiveData;
    }

    public LiveData getPercentagePositionData() {
        MenuInfoRepository menuInfoRepository = this.mInfoRepository;
        MutableLiveData mutableLiveData = this.mPercentagePositionData;
        Objects.requireNonNull(mutableLiveData);
        mutableLiveData.setValue(menuInfoRepository.mPercentagePosition);
        return mutableLiveData;
    }

    public LiveData getPositionData() {
        return this.mPositionData;
    }

    public LiveData getSizeTypeData() {
        MenuInfoRepository menuInfoRepository = this.mInfoRepository;
        MutableLiveData mutableLiveData = this.mSizeTypeData;
        Objects.requireNonNull(mutableLiveData);
        MenuViewModel$$ExternalSyntheticLambda2 menuViewModel$$ExternalSyntheticLambda2 = new MenuViewModel$$ExternalSyntheticLambda2(0);
        menuViewModel$$ExternalSyntheticLambda2.f$0 = mutableLiveData;
        VarHandle.storeStoreFence();
        menuInfoRepository.loadMenuSizeType(menuViewModel$$ExternalSyntheticLambda2);
        return mutableLiveData;
    }

    public LiveData getTargetFeaturesData() {
        MenuInfoRepository menuInfoRepository = this.mInfoRepository;
        MutableLiveData mutableLiveData = this.mOriginalTargets;
        Objects.requireNonNull(mutableLiveData);
        MenuViewModel$$ExternalSyntheticLambda2 menuViewModel$$ExternalSyntheticLambda2 = new MenuViewModel$$ExternalSyntheticLambda2(1);
        menuViewModel$$ExternalSyntheticLambda2.f$0 = mutableLiveData;
        VarHandle.storeStoreFence();
        menuViewModel$$ExternalSyntheticLambda2.onReady(AccessibilityTargetHelper.getTargets(menuInfoRepository.mContext, 1));
        Executor executor = menuInfoRepository.threadExecutor;
        if (executor != null) {
            MenuInfoRepository$$ExternalSyntheticLambda2 menuInfoRepository$$ExternalSyntheticLambda2 = new MenuInfoRepository$$ExternalSyntheticLambda2(0);
            menuInfoRepository$$ExternalSyntheticLambda2.f$0 = menuInfoRepository;
            menuInfoRepository$$ExternalSyntheticLambda2.f$1 = menuViewModel$$ExternalSyntheticLambda2;
            VarHandle.storeStoreFence();
            executor.execute(menuInfoRepository$$ExternalSyntheticLambda2);
        }
        return this.mMenuTargets;
    }

    @VisibleForTesting
    public void onGuardedSceneChanged(boolean z) {
        this.mIsGuardedScene.setValue(Boolean.valueOf(z));
    }

    public final void recalculateTargetFeatures(List list, Boolean bool, Boolean bool2, Boolean bool3) {
        MediatorLiveData mediatorLiveData = this.mMenuTargets;
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        Boolean bool4 = Boolean.TRUE;
        if ((!bool4.equals(bool) && !bool4.equals(bool2)) || bool3.booleanValue()) {
            mediatorLiveData.setValue(list);
            return;
        }
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(this.mMoreOptionsTarget);
        mediatorLiveData.setValue(arrayList);
    }
}
