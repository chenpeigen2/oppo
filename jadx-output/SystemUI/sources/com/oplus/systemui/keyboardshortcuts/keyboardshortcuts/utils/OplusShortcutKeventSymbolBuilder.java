package com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.utils;

import android.content.Context;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import com.android.systemui.keyboard.shortcut.data.repository.ShortcutHelperKeys;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.domain.source.OplusKeyboardShortcutsDataSourceFactory;
import com.oplus.systemui.keyboardshortcuts.keyboardshortcuts.helper.OplusKeyboardShortcutsSettings;
import com.oplus.transition.OplusAnimationController;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import src.com.oplus.systemui.keyboardshortcuts.dialog.source.OplusKeyboardShortcutsDataSource;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusShortcutKeventSymbolBuilder {
    public static final Companion Companion = new Companion();
    private static final List<Pair<Integer, String>> MODIFIER_MASK_AND_DEFAULT_NAMES = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Integer.valueOf(OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS), "Meta"), TuplesKt.to(131072, "Meta"), TuplesKt.to(Integer.valueOf(OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION), "Meta"), TuplesKt.to(4096, "Ctrl"), TuplesKt.to(Integer.valueOf(FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR), "Ctrl"), TuplesKt.to(2, "Alt"), TuplesKt.to(16, "Alt"), TuplesKt.to(32, "Alt"), TuplesKt.to(1, "Shift"), TuplesKt.to(64, "Shift"), TuplesKt.to(128, "Shift"), TuplesKt.to(4, "Sym"), TuplesKt.to(8192, "Ctrl"), TuplesKt.to(8, "Fn"), TuplesKt.to(134217728, "Double Tap"), TuplesKt.to(Integer.MIN_VALUE, "Long Press")});
    private static final String TAG = "OplusShortcutKeventSymbolBuilder";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final OplusShortcutKeventSymbol build(Context context, int i) {
        SparseArray sparseArray = new SparseArray();
        SparseArray sparseArray2 = new SparseArray();
        SparseArray sparseArray3 = new SparseArray();
        SparseArray sparseArray4 = new SparseArray();
        ArrayList arrayList = new ArrayList();
        OplusKeyboardShortcutsDataSource oplusKeyboardShortcutsDataSourceCreate = OplusKeyboardShortcutsDataSourceFactory.create(OplusKeyboardShortcutsSettings.getKeyboardShortModel(context));
        for (Map.Entry<Integer, Function1> entry : ShortcutHelperKeys.INSTANCE.getSpecialKeyLabels().entrySet()) {
            int iIntValue = entry.getKey().intValue();
            Function1 value = entry.getValue();
            if (sparseArray3.get(iIntValue) == null) {
                sparseArray3.put(iIntValue, value.invoke(context));
            }
        }
        oplusKeyboardShortcutsDataSourceCreate.buildSpecialCharactersAndModifiers(context, sparseArray4, sparseArray2, sparseArray, sparseArray3);
        for (Pair<Integer, String> pair : MODIFIER_MASK_AND_DEFAULT_NAMES) {
            int iIntValue2 = ((Number) pair.component1()).intValue();
            String str = (String) pair.component2();
            arrayList.add(Integer.valueOf(iIntValue2));
            if (sparseArray.get(iIntValue2) == null) {
                sparseArray.put(iIntValue2, str);
            }
        }
        return new OplusShortcutKeventSymbol(sparseArray, sparseArray2, arrayList, sparseArray4, sparseArray3, KeyCharacterMap.load(i), KeyCharacterMap.load(-1));
    }
}
