package com.android.systemui.people.ui.viewmodel;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.android.systemui.people.data.repository.PeopleTileRepository;
import com.android.systemui.people.data.repository.PeopleWidgetRepository;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PeopleViewModel extends ViewModel {
    private final StateFlow appWidgetId;
    private final Function0 clearResult;
    private final Function1 onTileClicked;
    private final Function0 onTileRefreshRequested;
    private final Function0 onUserJourneyCancelled;
    private final Function1 onWidgetIdChanged;
    private final StateFlow priorityTiles;
    private final StateFlow recentTiles;
    private final StateFlow result;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Result {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Cancelled extends Result {
            public static final Cancelled INSTANCE = new Cancelled();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Success extends Result {
            private final Intent data;

            public Success(Intent intent) {
                this.data = intent;
            }

            public final Intent getData() {
                return this.data;
            }
        }
    }

    public PeopleViewModel(StateFlow stateFlow, StateFlow stateFlow2, StateFlow stateFlow3, StateFlow stateFlow4, Function0 function0, Function1 function1, Function0 function02, Function1 function12, Function0 function03) {
        this.priorityTiles = stateFlow;
        this.recentTiles = stateFlow2;
        this.appWidgetId = stateFlow3;
        this.result = stateFlow4;
        this.onTileRefreshRequested = function0;
        this.onWidgetIdChanged = function1;
        this.clearResult = function02;
        this.onTileClicked = function12;
        this.onUserJourneyCancelled = function03;
    }

    public final StateFlow getAppWidgetId() {
        return this.appWidgetId;
    }

    public final Function0 getClearResult() {
        return this.clearResult;
    }

    public final Function1 getOnTileClicked() {
        return this.onTileClicked;
    }

    public final Function0 getOnTileRefreshRequested() {
        return this.onTileRefreshRequested;
    }

    public final Function0 getOnUserJourneyCancelled() {
        return this.onUserJourneyCancelled;
    }

    public final Function1 getOnWidgetIdChanged() {
        return this.onWidgetIdChanged;
    }

    public final StateFlow getPriorityTiles() {
        return this.priorityTiles;
    }

    public final StateFlow getRecentTiles() {
        return this.recentTiles;
    }

    public final StateFlow getResult() {
        return this.result;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory implements ViewModelProvider.Factory {
        private final Context context;
        private final PeopleTileRepository tileRepository;
        private final PeopleWidgetRepository widgetRepository;

        public Factory(Context context, PeopleTileRepository peopleTileRepository, PeopleWidgetRepository peopleWidgetRepository) {
            this.context = context;
            this.tileRepository = peopleTileRepository;
            this.widgetRepository = peopleWidgetRepository;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public <T extends ViewModel> T create(Class<T> cls) {
            if (!Intrinsics.areEqual(cls, PeopleViewModel.class)) {
                Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
                return null;
            }
            Context context = this.context;
            PeopleTileRepository peopleTileRepository = this.tileRepository;
            PeopleWidgetRepository peopleWidgetRepository = this.widgetRepository;
            MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(PeopleViewModelKt.PeopleViewModel$priorityTiles(peopleTileRepository, context));
            MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(PeopleViewModelKt.PeopleViewModel$recentTiles(peopleTileRepository, context));
            MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(0);
            MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(null);
            return new PeopleViewModel(FlowKt.asStateFlow(MutableStateFlow), FlowKt.asStateFlow(MutableStateFlow2), FlowKt.asStateFlow(MutableStateFlow3), FlowKt.asStateFlow(MutableStateFlow4), new PeopleViewModelKt$PeopleViewModel$1(MutableStateFlow, MutableStateFlow2, peopleTileRepository, context), new PeopleViewModelKt$PeopleViewModel$2(MutableStateFlow3), new PeopleViewModelKt$PeopleViewModel$3(MutableStateFlow4), new PeopleViewModelKt$PeopleViewModel$4(MutableStateFlow3, peopleWidgetRepository, MutableStateFlow4), new PeopleViewModelKt$PeopleViewModel$5(MutableStateFlow4));
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
            return super.create(kClass, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
            return super.create(cls, creationExtras);
        }
    }
}
