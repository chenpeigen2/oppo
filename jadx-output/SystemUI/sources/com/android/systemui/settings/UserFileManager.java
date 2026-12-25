package com.android.systemui.settings;

import android.content.SharedPreferences;
import java.io.File;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface UserFileManager {
    File getFile(String str, int i);

    SharedPreferences getSharedPreferences(String str, int i, int i2);
}
