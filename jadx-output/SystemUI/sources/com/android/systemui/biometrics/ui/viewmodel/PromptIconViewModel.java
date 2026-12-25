package com.android.systemui.biometrics.ui.viewmodel;

import android.content.Context;
import android.content.res.Configuration;
import com.android.systemui.R;
import com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PromptIconViewModel extends ExclusiveActivatable {
    private final Flow activeBiometricAuthType;
    private final BiometricAuthIconViewModel.Factory biometricAuthIconViewModelFactory;
    private final Flow contentDescriptionId;
    private final Context context;
    private final Flow iconAsset;
    private final Flow iconPosition;
    private final Flow iconSize;
    private final Flow iconState;
    private final Flow iconViewRotation;
    private final BiometricAuthIconViewModel internal;
    public final int landscapeMediumBottomPadding;
    public final int landscapeMediumHorizontalPadding;
    public final int landscapeSmallBottomPadding;
    public final int landscapeSmallHorizontalPadding;
    public final int portraitLargeScreenBottomPadding;
    public final int portraitMediumBottomPadding;
    public final int portraitSmallBottomPadding;
    private final PromptViewModel promptViewModel;
    private final Flow shouldAnimateIconView;
    private final Flow shouldLoopIconView;
    private final Flow showingError;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        PromptIconViewModel create(PromptViewModel promptViewModel, BiometricAuthIconViewModel.Factory factory);
    }

    public PromptIconViewModel(PromptViewModel promptViewModel, BiometricAuthIconViewModel.Factory factory, Context context) {
        this.promptViewModel = promptViewModel;
        this.biometricAuthIconViewModelFactory = factory;
        this.context = context;
        BiometricAuthIconViewModel biometricAuthIconViewModelCreate = factory.create(promptViewModel, null);
        this.internal = biometricAuthIconViewModelCreate;
        this.portraitSmallBottomPadding = context.getResources().getDimensionPixelSize(R.dimen.biometric_prompt_portrait_small_bottom_padding);
        this.portraitMediumBottomPadding = context.getResources().getDimensionPixelSize(R.dimen.biometric_prompt_portrait_medium_bottom_padding);
        this.portraitLargeScreenBottomPadding = context.getResources().getDimensionPixelSize(R.dimen.biometric_prompt_portrait_large_screen_bottom_padding);
        this.landscapeSmallBottomPadding = context.getResources().getDimensionPixelSize(R.dimen.biometric_prompt_landscape_small_bottom_padding);
        this.landscapeSmallHorizontalPadding = context.getResources().getDimensionPixelSize(R.dimen.biometric_prompt_landscape_small_horizontal_padding);
        this.landscapeMediumBottomPadding = context.getResources().getDimensionPixelSize(R.dimen.biometric_prompt_landscape_medium_bottom_padding);
        this.landscapeMediumHorizontalPadding = context.getResources().getDimensionPixelSize(R.dimen.biometric_prompt_landscape_medium_horizontal_padding);
        this.iconPosition = FlowKt.distinctUntilChanged(FlowKt.combine(biometricAuthIconViewModelCreate.getUdfpsSensorBounds(), promptViewModel.getSize(), promptViewModel.getPosition(), promptViewModel.getModalities(), new PromptIconViewModel$iconPosition$1(this, null)));
        this.iconSize = biometricAuthIconViewModelCreate.getIconSize();
        this.iconState = biometricAuthIconViewModelCreate.getIconState();
        this.activeBiometricAuthType = biometricAuthIconViewModelCreate.getActiveBiometricAuthType();
        this.contentDescriptionId = biometricAuthIconViewModelCreate.getContentDescriptionId();
        this.iconAsset = biometricAuthIconViewModelCreate.getIconAsset();
        this.iconViewRotation = biometricAuthIconViewModelCreate.getIconViewRotation();
        this.shouldAnimateIconView = biometricAuthIconViewModelCreate.getShouldAnimateIconView();
        this.shouldLoopIconView = biometricAuthIconViewModelCreate.getShouldLoopIconView();
        this.showingError = biometricAuthIconViewModelCreate.getShowingError();
    }

    public final Flow getActiveBiometricAuthType() {
        return this.activeBiometricAuthType;
    }

    public final Flow getContentDescriptionId() {
        return this.contentDescriptionId;
    }

    public final Flow getIconAsset() {
        return this.iconAsset;
    }

    public final Flow getIconPosition() {
        return this.iconPosition;
    }

    public final Flow getIconSize() {
        return this.iconSize;
    }

    public final Flow getIconState() {
        return this.iconState;
    }

    public final Flow getIconViewRotation() {
        return this.iconViewRotation;
    }

    public final BiometricAuthIconViewModel getInternal() {
        return this.internal;
    }

    public final int getLandscapeMediumBottomPadding() {
        return this.landscapeMediumBottomPadding;
    }

    public final int getLandscapeMediumHorizontalPadding() {
        return this.landscapeMediumHorizontalPadding;
    }

    public final int getLandscapeSmallBottomPadding() {
        return this.landscapeSmallBottomPadding;
    }

    public final int getLandscapeSmallHorizontalPadding() {
        return this.landscapeSmallHorizontalPadding;
    }

    public final int getPortraitLargeScreenBottomPadding() {
        return this.portraitLargeScreenBottomPadding;
    }

    public final int getPortraitMediumBottomPadding() {
        return this.portraitMediumBottomPadding;
    }

    public final int getPortraitSmallBottomPadding() {
        return this.portraitSmallBottomPadding;
    }

    public final Flow getShouldAnimateIconView() {
        return this.shouldAnimateIconView;
    }

    public final Flow getShouldLoopIconView() {
        return this.shouldLoopIconView;
    }

    public final Flow getShowingError() {
        return this.showingError;
    }

    public final void onConfigurationChanged(Configuration configuration) {
        this.internal.onConfigurationChanged(configuration);
    }

    public final void setPreviousIconWasError(boolean z) {
        this.internal.setPreviousIconWasError(z);
    }
}
