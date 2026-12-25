package com.android.systemui.biometrics.ui.viewmodel;

import android.R;
import android.content.Context;
import android.content.Intent;
import com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PromptFallbackViewModel {
    private final Flow clearIdentityCheckFallback;
    private final Flow credentialAllowed;
    private final Flow credentialKind;
    private final Flow credentialKindIcon;
    private final Flow credentialKindText;
    private final Flow fallbackOptions;
    private final Flow icCredentialButtonEnabled;
    private final Flow icCredentialSubtitle;
    private final Flow icShowFooter;
    private final Flow identityCheckActive;
    private final PromptSelectorInteractor promptSelectorInteractor;
    private final Flow showCredential;
    private final Flow showIdentityCheckCredentialFallback;
    private final Flow showManageIdentityCheck;
    private final Flow watchRangingState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        PromptFallbackViewModel create();
    }

    public PromptFallbackViewModel(PromptSelectorInteractor promptSelectorInteractor) {
        this.promptSelectorInteractor = promptSelectorInteractor;
        Flow watchRangingState = promptSelectorInteractor.getWatchRangingState();
        this.watchRangingState = watchRangingState;
        this.fallbackOptions = promptSelectorInteractor.getFallbackOptions();
        Flow flowIsIdentityCheckActive = promptSelectorInteractor.isIdentityCheckActive();
        this.identityCheckActive = flowIsIdentityCheckActive;
        Flow clearIdentityCheckFallback = promptSelectorInteractor.getClearIdentityCheckFallback();
        this.clearIdentityCheckFallback = clearIdentityCheckFallback;
        Flow flowIsCredentialAllowed = promptSelectorInteractor.isCredentialAllowed();
        this.credentialAllowed = flowIsCredentialAllowed;
        Flow credentialKind = promptSelectorInteractor.getCredentialKind();
        this.credentialKind = credentialKind;
        PromptFallbackViewModel$special$$inlined$map$1 promptFallbackViewModel$special$$inlined$map$1 = new PromptFallbackViewModel$special$$inlined$map$1(0);
        promptFallbackViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = watchRangingState;
        VarHandle.storeStoreFence();
        this.icCredentialButtonEnabled = promptFallbackViewModel$special$$inlined$map$1;
        PromptFallbackViewModel$special$$inlined$map$1 promptFallbackViewModel$special$$inlined$map$12 = new PromptFallbackViewModel$special$$inlined$map$1(1);
        promptFallbackViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = watchRangingState;
        VarHandle.storeStoreFence();
        this.icCredentialSubtitle = promptFallbackViewModel$special$$inlined$map$12;
        PromptFallbackViewModel$special$$inlined$map$1 promptFallbackViewModel$special$$inlined$map$13 = new PromptFallbackViewModel$special$$inlined$map$1(2);
        promptFallbackViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = watchRangingState;
        VarHandle.storeStoreFence();
        this.icShowFooter = promptFallbackViewModel$special$$inlined$map$13;
        this.showCredential = FlowKt.combine(flowIsCredentialAllowed, flowIsIdentityCheckActive, new PromptFallbackViewModel$showCredential$1(3, null));
        this.showIdentityCheckCredentialFallback = FlowKt.combine(flowIsCredentialAllowed, flowIsIdentityCheckActive, new PromptFallbackViewModel$showIdentityCheckCredentialFallback$1(3, null));
        this.showManageIdentityCheck = FlowKt.combine(flowIsCredentialAllowed, flowIsIdentityCheckActive, clearIdentityCheckFallback, new PromptFallbackViewModel$showManageIdentityCheck$1(4, null));
        PromptFallbackViewModel$special$$inlined$map$1 promptFallbackViewModel$special$$inlined$map$14 = new PromptFallbackViewModel$special$$inlined$map$1(3);
        promptFallbackViewModel$special$$inlined$map$14.$this_unsafeTransform$inlined = credentialKind;
        VarHandle.storeStoreFence();
        this.credentialKindIcon = promptFallbackViewModel$special$$inlined$map$14;
        PromptFallbackViewModel$special$$inlined$map$1 promptFallbackViewModel$special$$inlined$map$15 = new PromptFallbackViewModel$special$$inlined$map$1(4);
        promptFallbackViewModel$special$$inlined$map$15.$this_unsafeTransform$inlined = credentialKind;
        VarHandle.storeStoreFence();
        this.credentialKindText = promptFallbackViewModel$special$$inlined$map$15;
    }

    public final Flow getCredentialKindIcon() {
        return this.credentialKindIcon;
    }

    public final Flow getCredentialKindText() {
        return this.credentialKindText;
    }

    public final Flow getFallbackOptions() {
        return this.fallbackOptions;
    }

    public final Flow getIcCredentialButtonEnabled() {
        return this.icCredentialButtonEnabled;
    }

    public final Flow getIcCredentialSubtitle() {
        return this.icCredentialSubtitle;
    }

    public final Flow getIcShowFooter() {
        return this.icShowFooter;
    }

    public final PromptSelectorInteractor getPromptSelectorInteractor() {
        return this.promptSelectorInteractor;
    }

    public final Flow getShowCredential() {
        return this.showCredential;
    }

    public final Flow getShowIdentityCheckCredentialFallback() {
        return this.showIdentityCheckCredentialFallback;
    }

    public final Flow getShowManageIdentityCheck() {
        return this.showManageIdentityCheck;
    }

    public final void manageIdentityCheck(Context context) {
        String string = context.getString(R.string.lock_to_app_unlock_pattern);
        if (string.length() == 0) {
            string = "android.settings.SETTINGS";
        }
        Intent intent = new Intent(string).setPackage(context.getString(R.string.lock_to_app_unlock_pin));
        intent.addFlags(268435456);
        context.startActivity(intent);
    }
}
