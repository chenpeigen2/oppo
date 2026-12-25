package com.android.wm.shell.desktopai.dagger;

import android.annotation.NonNull;
import android.content.Context;
import android.service.personalcontext.PersonalContextManager;
import com.android.wm.shell.dagger.WMSingleton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ExtensionsModule {
    @WMSingleton
    public static PersonalContextManager providePersonalContextManager(@NonNull Context context) {
        return (PersonalContextManager) context.getSystemService(PersonalContextManager.class);
    }
}
