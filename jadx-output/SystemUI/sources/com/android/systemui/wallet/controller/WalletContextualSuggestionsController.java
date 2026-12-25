package com.android.systemui.wallet.controller;

import android.content.IntentFilter;
import android.os.UserHandle;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WalletContextualSuggestionsController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "WalletSuggestions";
    private final MutableStateFlow _suggestionCardIds;
    private final StateFlow allWalletCards;
    private final CoroutineScope applicationCoroutineScope;
    private final Set<Function1> cardsReceivedCallbacks = new LinkedHashSet();
    private final Flow contextualSuggestionCards;
    private final Flow contextualSuggestionsCardIds;
    private final QuickAccessWalletController walletController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public WalletContextualSuggestionsController(CoroutineScope coroutineScope, QuickAccessWalletController quickAccessWalletController, BroadcastDispatcher broadcastDispatcher, FeatureFlags featureFlags) {
        this.applicationCoroutineScope = coroutineScope;
        this.walletController = quickAccessWalletController;
        StateFlow stateFlowStateIn = featureFlags.isEnabled(Flags.ENABLE_WALLET_CONTEXTUAL_LOYALTY_CARDS) ? FlowKt.stateIn(FlowKt.onEach(FlowKt.transformLatest(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.intent.action.SCREEN_ON"), (UserHandle) null, 0, (String) null, 14), new WalletContextualSuggestionsController$special$$inlined$flatMapLatest$1(this, null)), new WalletContextualSuggestionsController$allWalletCards$2(this, null)), coroutineScope, SharingStarted.Companion.getEagerly(), CollectionsKt__CollectionsKt.emptyList()) : FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList()));
        this.allWalletCards = stateFlowStateIn;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(SetsKt__SetsKt.emptySet());
        this._suggestionCardIds = MutableStateFlow;
        StateFlow stateFlowAsStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.contextualSuggestionsCardIds = stateFlowAsStateFlow;
        this.contextualSuggestionCards = FlowKt.stateIn(FlowKt.combine(stateFlowStateIn, stateFlowAsStateFlow, new WalletContextualSuggestionsController$contextualSuggestionCards$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), CollectionsKt__CollectionsKt.emptyList());
    }

    public final StateFlow getAllWalletCards() {
        return this.allWalletCards;
    }

    public final Flow getContextualSuggestionCards() {
        return this.contextualSuggestionCards;
    }

    public final void registerWalletCardsReceivedCallback(Function1 function1) {
        this.cardsReceivedCallbacks.add(function1);
    }

    public final void setSuggestionCardIds(Set<String> set) {
        Object value;
        MutableStateFlow mutableStateFlow = this._suggestionCardIds;
        do {
            value = mutableStateFlow.getValue();
        } while (!((StateFlowImpl) mutableStateFlow).compareAndSet(value, set));
    }

    public final void unregisterWalletCardsReceivedCallback(Function1 function1) {
        this.cardsReceivedCallbacks.remove(function1);
    }
}
