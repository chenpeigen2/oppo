package com.android.systemui.accessibility.data.repository;

import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UserA11yQsShortcutsRepository {
    public static final Companion Companion = new Companion();
    public static final String SETTING_NAME = "accessibility_qs_targets";
    public static final String SETTING_SEPARATOR = ":";
    private final CoroutineScope applicationScope;
    private final CoroutineDispatcher backgroundDispatcher;
    private final SecureSettings secureSettings;
    private final SharedFlow targets;
    public final int userId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        UserA11yQsShortcutsRepository create(int i);
    }

    public UserA11yQsShortcutsRepository(int i, SecureSettings secureSettings, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.userId = i;
        this.secureSettings = secureSettings;
        this.applicationScope = coroutineScope;
        this.backgroundDispatcher = coroutineDispatcher;
        Flow flowOnStart = FlowKt.onStart(SettingsProxyExt.INSTANCE.observerFlow(secureSettings, i, SETTING_NAME), new UserA11yQsShortcutsRepository$targets$1(2, null));
        UserA11yQsShortcutsRepository$special$$inlined$map$1 userA11yQsShortcutsRepository$special$$inlined$map$1 = new UserA11yQsShortcutsRepository$special$$inlined$map$1();
        userA11yQsShortcutsRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
        userA11yQsShortcutsRepository$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.targets = FlowKt.shareIn(FlowKt.flowOn(userA11yQsShortcutsRepository$special$$inlined$map$1, coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), 1);
    }

    public static final Set access$getA11yQsShortcutTargets(UserA11yQsShortcutsRepository userA11yQsShortcutsRepository, int i) {
        String stringForUser = userA11yQsShortcutsRepository.secureSettings.getStringForUser(SETTING_NAME, i);
        if (stringForUser == null) {
            stringForUser = "";
        }
        List listSplit$default = StringsKt__StringsKt.split$default(stringForUser, new String[]{SETTING_SEPARATOR}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (((String) obj).length() != 0) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList);
    }

    public final SharedFlow getTargets() {
        return this.targets;
    }
}
