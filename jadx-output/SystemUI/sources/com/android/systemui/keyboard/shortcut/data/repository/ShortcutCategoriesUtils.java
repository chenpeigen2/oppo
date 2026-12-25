package com.android.systemui.keyboard.shortcut.data.repository;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.hardware.input.InputGestureData;
import android.hardware.input.InputManager;
import android.hardware.input.KeyGlyphMap;
import android.util.Log;
import android.view.InputDevice;
import android.view.KeyCharacterMap;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import com.android.systemui.keyboard.shortcut.data.model.InternalKeyboardShortcutGroup;
import com.android.systemui.keyboard.shortcut.data.model.InternalKeyboardShortcutInfo;
import com.android.systemui.keyboard.shortcut.shared.model.Shortcut;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCommand;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutHelperExclusions;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutIcon;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutKey;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutSubCategory;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.oplus.transition.OplusAnimationController;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShortcutCategoriesUtils {
    public static final Companion Companion = new Companion();
    private static final List<Integer> SUPPORTED_MODIFIERS = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS), 4096, 2, 1, 4, 8});
    private static final String TAG = "ShortcutCategoriesUtils";
    private final CoroutineContext backgroundCoroutineContext;
    private final Context context;
    private final InputManager inputManager;
    private final ShortcutHelperExclusions shortcutHelperExclusions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.data.repository.ShortcutCategoriesUtils$fetchSupportedKeyCodes$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $deviceId;
        final /* synthetic */ List<List<InternalKeyboardShortcutGroup>> $groupsFromAllSources;
        int label;
        final /* synthetic */ ShortcutCategoriesUtils this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(List list, ShortcutCategoriesUtils shortcutCategoriesUtils, int i, Continuation continuation) {
            super(2, continuation);
            this.$groupsFromAllSources = list;
            this.this$0 = shortcutCategoriesUtils;
            this.$deviceId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$groupsFromAllSources, this.this$0, this.$deviceId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            List<List<InternalKeyboardShortcutGroup>> list = this.$groupsFromAllSources;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List list2 = (List) it.next();
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList2, ((InternalKeyboardShortcutGroup) it2.next()).getItems());
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList2);
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                arrayList3.add(Boxing.boxInt(((InternalKeyboardShortcutInfo) obj2).getKeycode()));
            }
            List listDistinct = CollectionsKt___CollectionsKt.distinct(arrayList3);
            boolean[] zArrDeviceHasKeys = this.this$0.inputManager.deviceHasKeys(this.$deviceId, CollectionsKt___CollectionsKt.toIntArray(listDistinct));
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : listDistinct) {
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                ((Number) obj3).intValue();
                if (zArrDeviceHasKeys[i]) {
                    arrayList4.add(obj3);
                }
                i = i3;
            }
            return CollectionsKt___CollectionsKt.toSet(arrayList4);
        }
    }

    public ShortcutCategoriesUtils(Context context, CoroutineContext coroutineContext, InputManager inputManager, ShortcutHelperExclusions shortcutHelperExclusions) {
        this.context = context;
        this.backgroundCoroutineContext = coroutineContext;
        this.inputManager = inputManager;
        this.shortcutHelperExclusions = shortcutHelperExclusions;
    }

    public static int removeUnsupportedModifiers(int i) {
        Iterator<T> it = SUPPORTED_MODIFIERS.iterator();
        if (!it.hasNext()) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Empty collection can't be reduced.");
            return 0;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = Integer.valueOf(((Number) next).intValue() | ((Number) it.next()).intValue());
        }
        return i & ((Number) next).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v1, types: [com.android.systemui.keyboard.shortcut.shared.model.Shortcut] */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [com.android.systemui.keyboard.shortcut.shared.model.ShortcutIcon] */
    /* JADX WARN: Type inference failed for: r21v2 */
    public final ShortcutCategory fetchShortcutCategory(ShortcutCategoryType shortcutCategoryType, List<InternalKeyboardShortcutGroup> list, InputDevice inputDevice, Set<Integer> set) {
        Icon icon;
        KeyGlyphMap keyGlyphMap;
        KeyCharacterMap keyCharacterMap;
        String resPackage;
        boolean z;
        ?? shortcutIcon;
        ShortcutCategory shortcut;
        ShortcutCategory shortcutCategory;
        int[] functionRowKeys;
        ShortcutCategory shortcutCategory2 = null;
        if (shortcutCategoryType == null) {
            return null;
        }
        KeyGlyphMap keyGlyphMap2 = this.inputManager.getKeyGlyphMap(inputDevice.getId());
        KeyCharacterMap keyCharacterMap2 = inputDevice.getKeyCharacterMap();
        boolean zIsTrusted = shortcutCategoryType.isTrusted();
        List<InternalKeyboardShortcutGroup> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (InternalKeyboardShortcutGroup internalKeyboardShortcutGroup : list2) {
            String label = internalKeyboardShortcutGroup.getLabel();
            List<InternalKeyboardShortcutInfo> items = internalKeyboardShortcutGroup.getItems();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : items) {
                InternalKeyboardShortcutInfo internalKeyboardShortcutInfo = (InternalKeyboardShortcutInfo) obj;
                if (internalKeyboardShortcutInfo.getKeycode() != 0) {
                    shortcutCategory = shortcutCategory2;
                    if (!set.contains(Integer.valueOf(internalKeyboardShortcutInfo.getKeycode()))) {
                        if ((keyGlyphMap2 == null || (functionRowKeys = keyGlyphMap2.getFunctionRowKeys()) == null) ? false : ArraysKt___ArraysKt.contains(functionRowKeys, internalKeyboardShortcutInfo.getKeycode())) {
                        }
                    }
                    shortcutCategory2 = shortcutCategory;
                } else {
                    shortcutCategory = shortcutCategory2;
                }
                arrayList2.add(obj);
                shortcutCategory2 = shortcutCategory;
            }
            ShortcutCategory shortcutCategory3 = shortcutCategory2;
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                InternalKeyboardShortcutInfo internalKeyboardShortcutInfo2 = (InternalKeyboardShortcutInfo) obj2;
                ShortcutCommand shortcutCommand = toShortcutCommand(keyGlyphMap2, keyCharacterMap2, internalKeyboardShortcutInfo2);
                if (shortcutCommand == null) {
                    keyGlyphMap = keyGlyphMap2;
                    keyCharacterMap = keyCharacterMap2;
                    z = zIsTrusted;
                    shortcut = shortcutCategory3;
                } else {
                    String label2 = internalKeyboardShortcutInfo2.getLabel();
                    if (zIsTrusted && (icon = internalKeyboardShortcutInfo2.getIcon()) != null) {
                        keyGlyphMap = keyGlyphMap2;
                        keyCharacterMap = keyCharacterMap2;
                        if (icon.getType() == 2 && (resPackage = icon.getResPackage()) != null && resPackage.length() != 0 && icon.getResId() > 0) {
                            z = zIsTrusted;
                            shortcutIcon = new ShortcutIcon(icon.getResPackage(), icon.getResId());
                        }
                        shortcut = new Shortcut(label2, CollectionsKt__CollectionsJVMKt.listOf(shortcutCommand), (ShortcutIcon) shortcutIcon, this.shortcutHelperExclusions.isShortcutCustomizable(internalKeyboardShortcutInfo2.getLabel()), (String) null, (String) null, 104);
                    } else {
                        keyGlyphMap = keyGlyphMap2;
                        keyCharacterMap = keyCharacterMap2;
                    }
                    z = zIsTrusted;
                    shortcutIcon = shortcutCategory3;
                    shortcut = new Shortcut(label2, CollectionsKt__CollectionsJVMKt.listOf(shortcutCommand), (ShortcutIcon) shortcutIcon, this.shortcutHelperExclusions.isShortcutCustomizable(internalKeyboardShortcutInfo2.getLabel()), (String) null, (String) null, 104);
                }
                if (shortcut != null) {
                    arrayList3.add(shortcut);
                }
                keyGlyphMap2 = keyGlyphMap;
                keyCharacterMap2 = keyCharacterMap;
                zIsTrusted = z;
            }
            arrayList.add(new ShortcutSubCategory(label, arrayList3));
            shortcutCategory2 = shortcutCategory3;
        }
        ShortcutCategory shortcutCategory4 = shortcutCategory2;
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj3 = arrayList.get(i2);
            i2++;
            if (!((ShortcutSubCategory) obj3).getShortcuts().isEmpty()) {
                arrayList4.add(obj3);
            }
        }
        if (!arrayList4.isEmpty()) {
            return new ShortcutCategory(shortcutCategoryType, arrayList4);
        }
        Log.w(TAG, "Empty sub categories after converting " + list);
        return shortcutCategory4;
    }

    public final Object fetchSupportedKeyCodes(int i, List<? extends List<InternalKeyboardShortcutGroup>> list, Continuation continuation) {
        return BuildersKt.withContext(this.backgroundCoroutineContext, new AnonymousClass2(list, this, i, null), continuation);
    }

    public final ShortcutCommand toShortcutCommand(KeyGlyphMap keyGlyphMap, KeyCharacterMap keyCharacterMap, InternalKeyboardShortcutInfo internalKeyboardShortcutInfo) {
        ArrayList arrayList = new ArrayList();
        int modifiers = internalKeyboardShortcutInfo.getModifiers();
        Iterator<T> it = SUPPORTED_MODIFIERS.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if ((iIntValue & modifiers) != 0) {
                ShortcutKey shortcutModifierKey = toShortcutModifierKey(iIntValue, keyGlyphMap);
                if (shortcutModifierKey == null) {
                    return null;
                }
                arrayList.add(shortcutModifierKey);
                modifiers &= ~iIntValue;
            }
        }
        if (modifiers != 0) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(modifiers, "Unsupported modifiers remaining: ", TAG);
            return null;
        }
        if (internalKeyboardShortcutInfo.getKeycode() != 0 || Intrinsics.compare((int) internalKeyboardShortcutInfo.getBaseCharacter(), 0) > 0) {
            ShortcutKey shortcutKey = toShortcutKey(keyGlyphMap, keyCharacterMap, internalKeyboardShortcutInfo.getKeycode(), internalKeyboardShortcutInfo.getBaseCharacter());
            if (shortcutKey == null) {
                return null;
            }
            arrayList.add(shortcutKey);
        }
        if (!arrayList.isEmpty()) {
            return new ShortcutCommand(arrayList, internalKeyboardShortcutInfo.isCustomShortcut);
        }
        Log.w(TAG, "No keys for " + internalKeyboardShortcutInfo);
        return null;
    }

    public final ShortcutKey toShortcutKey(KeyGlyphMap keyGlyphMap, KeyCharacterMap keyCharacterMap, int i, char c) {
        Drawable drawableForKeycode = keyGlyphMap != null ? keyGlyphMap.getDrawableForKeycode(this.context, i) : null;
        if (drawableForKeycode != null) {
            return new ShortcutKey.Icon.DrawableIcon(drawableForKeycode);
        }
        ShortcutHelperKeys shortcutHelperKeys = ShortcutHelperKeys.INSTANCE;
        Integer num = shortcutHelperKeys.getKeyIcons().get(Integer.valueOf(i));
        if (num != null) {
            return new ShortcutKey.Icon.ResIdIcon(num.intValue());
        }
        if (Intrinsics.compare((int) c, 0) > 0) {
            return new ShortcutKey.Text(String.valueOf(c).toUpperCase(Locale.ROOT));
        }
        Function1 function1 = shortcutHelperKeys.getSpecialKeyLabels().get(Integer.valueOf(i));
        if (function1 != null) {
            return new ShortcutKey.Text((String) function1.invoke(this.context));
        }
        char displayLabel = keyCharacterMap.getDisplayLabel(i);
        if (displayLabel != 0) {
            return new ShortcutKey.Text(String.valueOf(displayLabel));
        }
        RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "Couldn't find label or icon for key: ", TAG);
        return null;
    }

    public final ShortcutKey toShortcutModifierKey(int i, KeyGlyphMap keyGlyphMap) {
        Drawable drawableForModifierState = keyGlyphMap != null ? keyGlyphMap.getDrawableForModifierState(this.context, i) : null;
        if (drawableForModifierState != null) {
            return new ShortcutKey.Icon.DrawableIcon(drawableForModifierState);
        }
        if (i == 65536) {
            return new ShortcutKey.Icon.ResIdIcon(ShortcutHelperKeys.INSTANCE.getMetaModifierIconResId());
        }
        Function1 function1 = ShortcutHelperKeys.INSTANCE.getModifierLabels().get(Integer.valueOf(i));
        if (function1 != null) {
            return new ShortcutKey.Text((String) function1.invoke(this.context));
        }
        Log.wtf("TAG", "Couldn't find label or icon for modifier " + i);
        return null;
    }

    public final List<ShortcutKey> toShortcutModifierKeys(int i, KeyGlyphMap keyGlyphMap) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = SUPPORTED_MODIFIERS.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if ((iIntValue & i) != 0) {
                ShortcutKey shortcutModifierKey = toShortcutModifierKey(iIntValue, keyGlyphMap);
                if (shortcutModifierKey == null) {
                    return null;
                }
                arrayList.add(shortcutModifierKey);
                i &= ~iIntValue;
            }
        }
        return arrayList;
    }

    public final ShortcutCommand toShortcutCommand(KeyGlyphMap keyGlyphMap, KeyCharacterMap keyCharacterMap, InputGestureData.KeyTrigger keyTrigger) {
        return toShortcutCommand(keyGlyphMap, keyCharacterMap, new InternalKeyboardShortcutInfo((String) null, keyTrigger.getKeycode(), keyTrigger.getModifierState(), (char) 0, (Icon) null, 57));
    }
}
