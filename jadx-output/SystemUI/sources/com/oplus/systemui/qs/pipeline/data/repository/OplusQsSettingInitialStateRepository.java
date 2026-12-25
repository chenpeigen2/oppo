package com.oplus.systemui.qs.pipeline.data.repository;

import android.text.TextUtils;
import com.android.systemui.qs.pipeline.data.repository.IQsSettingInitialStateRepository;
import com.android.systemui.util.settings.SecureSettings;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsSettingInitialStateRepository implements IQsSettingInitialStateRepository {
    private final HashMap<Integer, List<String>> initQsSettings = new HashMap<>();
    private final SecureSettings secureSettings;

    public OplusQsSettingInitialStateRepository(SecureSettings secureSettings) {
        this.secureSettings = secureSettings;
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.IQsSettingInitialStateRepository
    public synchronized List<String> getInitOrCurrentTileSpecs(int i) {
        List listSplit$default;
        if (FeatureOption.INSTANCE.getFirstApiLevel() > 35) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List arrayList = this.initQsSettings.get(Integer.valueOf(i));
        if (arrayList == null) {
            String stringForUser = this.secureSettings.getStringForUser(QsSettingsValueProxy.KEY_TILES_SETTING, i);
            if (TextUtils.isEmpty(stringForUser) || stringForUser == null || (listSplit$default = StringsKt__StringsKt.split$default(stringForUser, new String[]{","}, 0, 6)) == null) {
                List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                arrayList = listEmptyList;
            } else {
                arrayList = new ArrayList();
                for (Object obj : listSplit$default) {
                    if (!TextUtils.isEmpty((String) obj)) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.IQsSettingInitialStateRepository
    public synchronized List<String> getInitTileSpecs(int i) {
        if (FeatureOption.INSTANCE.getFirstApiLevel() > 35) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<String> listEmptyList = this.initQsSettings.get(Integer.valueOf(i));
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return listEmptyList;
    }

    @Override // com.android.systemui.qs.pipeline.data.repository.IQsSettingInitialStateRepository
    public synchronized void setInitTileSpecs(int i, List<String> list) {
        if (FeatureOption.INSTANCE.getFirstApiLevel() > 35) {
            return;
        }
        this.initQsSettings.put(Integer.valueOf(i), list);
    }
}
