package com.android.systemui.keyboard.shortcut.domain.interactor;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.keyboard.shortcut.data.repository.DefaultShortcutCategoriesRepository;
import com.android.systemui.keyboard.shortcut.data.repository.ShortcutCategoriesRepository;
import com.android.systemui.keyboard.shortcut.extensions.ShortcutKeyExtensionsKt;
import com.android.systemui.keyboard.shortcut.shared.model.Shortcut;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategory;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCommand;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutKey;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutSubCategory;
import com.oplusos.systemui.common.feature.FeatureOption;
import dagger.Lazy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShortcutHelperCategoriesInteractor {
    private final Flow appsShortcutCategories;
    private final Context context;
    private final ShortcutCategoriesRepository defaultCategoriesRepository;
    private final Flow shortcutCategories;

    public ShortcutHelperCategoriesInteractor(Context context, ShortcutCategoriesRepository shortcutCategoriesRepository, ShortcutCategoriesRepository shortcutCategoriesRepository2, Lazy lazy, ShortcutHelperCustomizationModeInteractor shortcutHelperCustomizationModeInteractor) {
        this.context = context;
        this.defaultCategoriesRepository = shortcutCategoriesRepository;
        FeatureOption.INSTANCE.getClass();
        Flow categories = FeatureOption.isExpRegion() ? ((ShortcutCategoriesRepository) lazy.get()).getCategories() : FlowKt.flowOf(CollectionsKt__CollectionsKt.emptyList());
        this.appsShortcutCategories = categories;
        this.shortcutCategories = FlowKt.combine(shortcutCategoriesRepository.getCategories(), shortcutCategoriesRepository2.getCategories(), categories, shortcutHelperCustomizationModeInteractor.isCustomizationModeEnabled(), new ShortcutHelperCategoriesInteractor$shortcutCategories$1(this, null));
    }

    public static final List access$groupCategories(ShortcutHelperCategoriesInteractor shortcutHelperCategoriesInteractor, List list) {
        int i;
        shortcutHelperCategoriesInteractor.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            ShortcutCategoryType type = ((ShortcutCategory) obj).getType();
            Object arrayList = linkedHashMap.get(type);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(type, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        Set setEntrySet = linkedHashMap.entrySet();
        int i2 = 10;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10));
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            ShortcutCategoryType shortcutCategoryType = (ShortcutCategoryType) entry.getKey();
            List list2 = (List) entry.getValue();
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList3, ((ShortcutCategory) it2.next()).getSubCategories());
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            int size = arrayList3.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                String label = ((ShortcutSubCategory) obj2).getLabel();
                Object arrayList4 = linkedHashMap2.get(label);
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                    linkedHashMap2.put(label, arrayList4);
                }
                ((List) arrayList4).add(obj2);
            }
            Set setEntrySet2 = linkedHashMap2.entrySet();
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet2, i2));
            Iterator it3 = setEntrySet2.iterator();
            while (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it3.next();
                String str = (String) entry2.getKey();
                List list3 = (List) entry2.getValue();
                ArrayList arrayList6 = new ArrayList();
                Iterator it4 = list3.iterator();
                while (it4.hasNext()) {
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList6, ((ShortcutSubCategory) it4.next()).getShortcuts());
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                int size2 = arrayList6.size();
                int i5 = i3;
                while (i5 < size2) {
                    Object obj3 = arrayList6.get(i5);
                    i5++;
                    String label2 = ((Shortcut) obj3).getLabel();
                    Object arrayList7 = linkedHashMap3.get(label2);
                    if (arrayList7 == null) {
                        arrayList7 = new ArrayList();
                        linkedHashMap3.put(label2, arrayList7);
                    }
                    ((List) arrayList7).add(obj3);
                }
                Set setEntrySet3 = linkedHashMap3.entrySet();
                ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet3, i2));
                Iterator it5 = setEntrySet3.iterator();
                while (it5.hasNext()) {
                    Map.Entry entry3 = (Map.Entry) it5.next();
                    String str2 = (String) entry3.getKey();
                    List list4 = (List) entry3.getValue();
                    Shortcut shortcut = (Shortcut) list4.get(i3);
                    List list5 = list4;
                    ArrayList arrayList9 = new ArrayList();
                    Iterator it6 = list5.iterator();
                    while (it6.hasNext()) {
                        CollectionsKt__MutableCollectionsKt.addAll(arrayList9, ((Shortcut) it6.next()).getCommands());
                    }
                    List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList9, new ShortcutHelperCategoriesInteractor$groupShortcutsInSubcategory$lambda$10$$inlined$sortedBy$1());
                    ArrayList arrayList10 = new ArrayList();
                    Iterator it7 = list5.iterator();
                    while (it7.hasNext()) {
                        CollectionsKt__MutableCollectionsKt.addAll(arrayList10, ((Shortcut) it7.next()).getCommands());
                    }
                    String string = shortcutHelperCategoriesInteractor.context.getString(R.string.shortcut_helper_add_shortcut_dialog_placeholder);
                    String string2 = shortcutHelperCategoriesInteractor.context.getString(R.string.shortcut_helper_key_combinations_and_conjunction);
                    Iterator it8 = it;
                    String string3 = shortcutHelperCategoriesInteractor.context.getString(R.string.shortcut_helper_key_combinations_or_separator);
                    StringBuilder sb = new StringBuilder();
                    Iterator it9 = it3;
                    sb.append(str2 + ", " + string);
                    int size3 = arrayList10.size();
                    Iterator it10 = it5;
                    int i6 = 0;
                    int i7 = 0;
                    while (i6 < size3) {
                        Object obj4 = arrayList10.get(i6);
                        i6++;
                        int i8 = i7 + 1;
                        if (i7 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                            throw null;
                        }
                        ShortcutCommand shortcutCommand = (ShortcutCommand) obj4;
                        if (i7 > 0) {
                            sb.append(", " + string3);
                        }
                        int i9 = 0;
                        for (Object obj5 : shortcutCommand.getKeys()) {
                            int i10 = i9 + 1;
                            if (i9 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                                throw null;
                            }
                            String str3 = string3;
                            ShortcutKey shortcutKey = (ShortcutKey) obj5;
                            int i11 = size3;
                            if (i9 > 0) {
                                i = i6;
                                sb.append(" " + string2);
                            } else {
                                i = i6;
                            }
                            String contentDescription = ShortcutKeyExtensionsKt.toContentDescription(shortcutKey, shortcutHelperCategoriesInteractor.context);
                            if (contentDescription != null) {
                                sb.append(" ".concat(contentDescription));
                            }
                            i6 = i;
                            size3 = i11;
                            i9 = i10;
                            string3 = str3;
                        }
                        i7 = i8;
                    }
                    arrayList8.add(shortcut.copy(shortcut.label, listSortedWith, shortcut.icon, sb.toString(), shortcut.isCustomizable, shortcut.pkgName, shortcut.className));
                    it = it8;
                    it3 = it9;
                    it5 = it10;
                    i3 = 0;
                }
                arrayList5.add(new ShortcutSubCategory(str, arrayList8));
                it = it;
                i2 = 10;
                i3 = 0;
            }
            arrayList2.add(new ShortcutCategory(shortcutCategoryType, arrayList5));
            it = it;
            i2 = 10;
        }
        return arrayList2;
    }

    public final DefaultShortcutCategoriesRepository getDefaultRepository() {
        return (DefaultShortcutCategoriesRepository) this.defaultCategoriesRepository;
    }

    public final Flow getShortcutCategories() {
        return this.shortcutCategories;
    }
}
