package com.android.systemui.keyboard.shortcut.data.repository;

import com.android.systemui.keyboard.shortcut.data.source.KeyboardShortcutGroupsSource;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DefaultShortcutCategoriesRepository implements ShortcutCategoriesRepository {
    private final CoroutineScope backgroundScope;
    private final Flow categories;
    private final List<InternalGroupsSource> sources;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InternalGroupsSource {
        private final KeyboardShortcutGroupsSource source;
        private final Function1 typeProvider;

        public InternalGroupsSource(KeyboardShortcutGroupsSource keyboardShortcutGroupsSource, Function1 function1) {
            this.source = keyboardShortcutGroupsSource;
            this.typeProvider = function1;
        }

        public final KeyboardShortcutGroupsSource getSource() {
            return this.source;
        }

        public final Function1 getTypeProvider() {
            return this.typeProvider;
        }
    }

    public DefaultShortcutCategoriesRepository(CoroutineScope coroutineScope, KeyboardShortcutGroupsSource keyboardShortcutGroupsSource, KeyboardShortcutGroupsSource keyboardShortcutGroupsSource2, KeyboardShortcutGroupsSource keyboardShortcutGroupsSource3, KeyboardShortcutGroupsSource keyboardShortcutGroupsSource4, KeyboardShortcutGroupsSource keyboardShortcutGroupsSource5, KeyboardShortcutGroupsSource keyboardShortcutGroupsSource6, ShortcutHelperInputDeviceRepository shortcutHelperInputDeviceRepository, ShortcutCategoriesUtils shortcutCategoriesUtils) {
        this.backgroundScope = coroutineScope;
        final int i = 0;
        InternalGroupsSource internalGroupsSource = new InternalGroupsSource(keyboardShortcutGroupsSource, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.DefaultShortcutCategoriesRepository$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i) {
                    case 0:
                        return ShortcutCategoryType.System.INSTANCE;
                    case 1:
                        return ShortcutCategoryType.MultiTasking.INSTANCE;
                    case 2:
                        return ShortcutCategoryType.AppCategories.INSTANCE;
                    case 3:
                        return ShortcutCategoryType.InputMethodEditor.INSTANCE;
                    default:
                        return ShortcutCategoryType.Accessibility.INSTANCE;
                }
            }
        });
        final int i2 = 1;
        InternalGroupsSource internalGroupsSource2 = new InternalGroupsSource(keyboardShortcutGroupsSource2, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.DefaultShortcutCategoriesRepository$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i2) {
                    case 0:
                        return ShortcutCategoryType.System.INSTANCE;
                    case 1:
                        return ShortcutCategoryType.MultiTasking.INSTANCE;
                    case 2:
                        return ShortcutCategoryType.AppCategories.INSTANCE;
                    case 3:
                        return ShortcutCategoryType.InputMethodEditor.INSTANCE;
                    default:
                        return ShortcutCategoryType.Accessibility.INSTANCE;
                }
            }
        });
        final int i3 = 2;
        InternalGroupsSource internalGroupsSource3 = new InternalGroupsSource(keyboardShortcutGroupsSource3, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.DefaultShortcutCategoriesRepository$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i3) {
                    case 0:
                        return ShortcutCategoryType.System.INSTANCE;
                    case 1:
                        return ShortcutCategoryType.MultiTasking.INSTANCE;
                    case 2:
                        return ShortcutCategoryType.AppCategories.INSTANCE;
                    case 3:
                        return ShortcutCategoryType.InputMethodEditor.INSTANCE;
                    default:
                        return ShortcutCategoryType.Accessibility.INSTANCE;
                }
            }
        });
        final int i4 = 3;
        InternalGroupsSource internalGroupsSource4 = new InternalGroupsSource(keyboardShortcutGroupsSource4, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.DefaultShortcutCategoriesRepository$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i4) {
                    case 0:
                        return ShortcutCategoryType.System.INSTANCE;
                    case 1:
                        return ShortcutCategoryType.MultiTasking.INSTANCE;
                    case 2:
                        return ShortcutCategoryType.AppCategories.INSTANCE;
                    case 3:
                        return ShortcutCategoryType.InputMethodEditor.INSTANCE;
                    default:
                        return ShortcutCategoryType.Accessibility.INSTANCE;
                }
            }
        });
        final int i5 = 4;
        InternalGroupsSource internalGroupsSource5 = new InternalGroupsSource(keyboardShortcutGroupsSource6, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.DefaultShortcutCategoriesRepository$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i5) {
                    case 0:
                        return ShortcutCategoryType.System.INSTANCE;
                    case 1:
                        return ShortcutCategoryType.MultiTasking.INSTANCE;
                    case 2:
                        return ShortcutCategoryType.AppCategories.INSTANCE;
                    case 3:
                        return ShortcutCategoryType.InputMethodEditor.INSTANCE;
                    default:
                        return ShortcutCategoryType.Accessibility.INSTANCE;
                }
            }
        });
        DefaultShortcutCategoriesRepository$$ExternalSyntheticLambda5 defaultShortcutCategoriesRepository$$ExternalSyntheticLambda5 = new DefaultShortcutCategoriesRepository$$ExternalSyntheticLambda5();
        defaultShortcutCategoriesRepository$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        this.sources = CollectionsKt__CollectionsKt.listOf((Object[]) new InternalGroupsSource[]{internalGroupsSource, internalGroupsSource2, internalGroupsSource3, internalGroupsSource4, internalGroupsSource5, new InternalGroupsSource(keyboardShortcutGroupsSource5, defaultShortcutCategoriesRepository$$ExternalSyntheticLambda5)});
        StateFlow activeInputDevice = shortcutHelperInputDeviceRepository.getActiveInputDevice();
        DefaultShortcutCategoriesRepository$special$$inlined$map$1 defaultShortcutCategoriesRepository$special$$inlined$map$1 = new DefaultShortcutCategoriesRepository$special$$inlined$map$1();
        defaultShortcutCategoriesRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = activeInputDevice;
        defaultShortcutCategoriesRepository$special$$inlined$map$1.this$0 = this;
        defaultShortcutCategoriesRepository$special$$inlined$map$1.$shortcutCategoriesUtils$inlined = shortcutCategoriesUtils;
        VarHandle.storeStoreFence();
        this.categories = FlowKt.stateIn(defaultShortcutCategoriesRepository$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.getLazily(), CollectionsKt__CollectionsKt.emptyList());
    }

    public final List<KeyboardShortcutGroupsSource> getAllSources() {
        List<InternalGroupsSource> list = this.sources;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InternalGroupsSource) it.next()).getSource());
        }
        return arrayList;
    }

    @Override // com.android.systemui.keyboard.shortcut.data.repository.ShortcutCategoriesRepository
    public Flow getCategories() {
        return this.categories;
    }
}
