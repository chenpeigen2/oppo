package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.interactor;

import android.content.Context;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.data.OplusShortcutCategoriesRepository;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.data.OplusShortcutInputDeviceRepository;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.data.OplusShortcutStateRepository;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.helper.OplusKeyboardShortcutsHelper;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.utils.OplusShortcutKeventSymbolBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusShortcutHelperCategoriesInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusShortcutHelperCategoriesInteractor";
    private final CoroutineDispatcher backgroundDispatcher;
    private final OplusShortcutCategoriesRepository categoriesRepository;
    private final Context context;
    private final Flow displayUiState;
    private final OplusShortcutInputDeviceRepository inputDeviceRepository;
    private final OplusKeyboardShortcutsHelper keyboardShortcutsHelper;
    private final OplusKeyboardShortcutsListMapper listMapper;
    private final OplusShortcutKeventSymbolBuilder shortcutKeventSymbolBuilder;
    private final OplusShortcutStateRepository stateRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusShortcutHelperCategoriesInteractor(Context context, OplusShortcutCategoriesRepository oplusShortcutCategoriesRepository, OplusShortcutStateRepository oplusShortcutStateRepository, OplusShortcutInputDeviceRepository oplusShortcutInputDeviceRepository, OplusShortcutKeventSymbolBuilder oplusShortcutKeventSymbolBuilder, OplusKeyboardShortcutsListMapper oplusKeyboardShortcutsListMapper, OplusKeyboardShortcutsHelper oplusKeyboardShortcutsHelper, CoroutineDispatcher coroutineDispatcher) {
        this.context = context;
        this.categoriesRepository = oplusShortcutCategoriesRepository;
        this.stateRepository = oplusShortcutStateRepository;
        this.inputDeviceRepository = oplusShortcutInputDeviceRepository;
        this.shortcutKeventSymbolBuilder = oplusShortcutKeventSymbolBuilder;
        this.listMapper = oplusKeyboardShortcutsListMapper;
        this.keyboardShortcutsHelper = oplusKeyboardShortcutsHelper;
        this.backgroundDispatcher = coroutineDispatcher;
        this.displayUiState = FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.combine(oplusShortcutCategoriesRepository.getCategories(), oplusShortcutStateRepository.getState(), oplusShortcutInputDeviceRepository.getActiveInputDevice(), new OplusShortcutHelperCategoriesInteractor$displayUiState$1(this, null))), coroutineDispatcher);
    }

    public final OplusShortcutHelperCategoriesInteractor copy(Context context, OplusShortcutCategoriesRepository oplusShortcutCategoriesRepository, OplusShortcutStateRepository oplusShortcutStateRepository, OplusShortcutInputDeviceRepository oplusShortcutInputDeviceRepository, OplusShortcutKeventSymbolBuilder oplusShortcutKeventSymbolBuilder, OplusKeyboardShortcutsListMapper oplusKeyboardShortcutsListMapper, OplusKeyboardShortcutsHelper oplusKeyboardShortcutsHelper, CoroutineDispatcher coroutineDispatcher) {
        return new OplusShortcutHelperCategoriesInteractor(context, oplusShortcutCategoriesRepository, oplusShortcutStateRepository, oplusShortcutInputDeviceRepository, oplusShortcutKeventSymbolBuilder, oplusKeyboardShortcutsListMapper, oplusKeyboardShortcutsHelper, coroutineDispatcher);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OplusShortcutHelperCategoriesInteractor)) {
            return false;
        }
        OplusShortcutHelperCategoriesInteractor oplusShortcutHelperCategoriesInteractor = (OplusShortcutHelperCategoriesInteractor) obj;
        return Intrinsics.areEqual(this.context, oplusShortcutHelperCategoriesInteractor.context) && Intrinsics.areEqual(this.categoriesRepository, oplusShortcutHelperCategoriesInteractor.categoriesRepository) && Intrinsics.areEqual(this.stateRepository, oplusShortcutHelperCategoriesInteractor.stateRepository) && Intrinsics.areEqual(this.inputDeviceRepository, oplusShortcutHelperCategoriesInteractor.inputDeviceRepository) && Intrinsics.areEqual(this.shortcutKeventSymbolBuilder, oplusShortcutHelperCategoriesInteractor.shortcutKeventSymbolBuilder) && Intrinsics.areEqual(this.listMapper, oplusShortcutHelperCategoriesInteractor.listMapper) && Intrinsics.areEqual(this.keyboardShortcutsHelper, oplusShortcutHelperCategoriesInteractor.keyboardShortcutsHelper) && Intrinsics.areEqual(this.backgroundDispatcher, oplusShortcutHelperCategoriesInteractor.backgroundDispatcher);
    }

    public final Flow getDisplayUiState() {
        return this.displayUiState;
    }

    public final int hashCode() {
        return this.backgroundDispatcher.hashCode() + ((this.keyboardShortcutsHelper.hashCode() + ((this.listMapper.hashCode() + ((this.shortcutKeventSymbolBuilder.hashCode() + ((this.inputDeviceRepository.hashCode() + ((this.stateRepository.hashCode() + ((this.categoriesRepository.hashCode() + (this.context.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "OplusShortcutHelperCategoriesInteractor(context=" + this.context + ", categoriesRepository=" + this.categoriesRepository + ", stateRepository=" + this.stateRepository + ", inputDeviceRepository=" + this.inputDeviceRepository + ", shortcutKeventSymbolBuilder=" + this.shortcutKeventSymbolBuilder + ", listMapper=" + this.listMapper + ", keyboardShortcutsHelper=" + this.keyboardShortcutsHelper + ", backgroundDispatcher=" + this.backgroundDispatcher + ")";
    }
}
