package com.android.systemui.shared.settings.data.repository;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SecureSettingsRepository {
    Flow boolSetting(String str, boolean z);

    Object getInt(String str, int i, Continuation continuation);

    Object getString(String str, Continuation continuation);

    Flow intSetting(String str, int i);

    Object setBoolean(String str, boolean z, Continuation continuation);

    Object setInt(String str, int i, Continuation continuation);

    Object setString(String str, String str2, Continuation continuation);

    Flow stringSetting(String str, String str2);
}
