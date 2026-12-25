package com.oplus.pantanal.seedling.file;

import android.content.Context;
import android.net.Uri;
import com.oplus.pantanal.seedling.bean.SeedlingHostEnum;
import java.io.File;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IFileShare {
    void deleteDefaultShareFile(String str, Context context);

    Uri getDefaultFileUri(String str, Context context);

    Uri getDefaultFileUri(String str, Context context, List<String> list, List<? extends SeedlingHostEnum> list2);

    File getDefaultShareFileByName(String str, Context context);

    File getDefaultShareFileDir(Context context);

    Uri getShareFileUri(String str, Context context);

    Uri getShareFileUri(String str, Context context, List<String> list, List<? extends SeedlingHostEnum> list2);

    Uri getShareFileUriByAuthority(String str, Context context, String str2);

    Uri getShareFileUriByAuthority(String str, Context context, String str2, List<String> list, List<? extends SeedlingHostEnum> list2);
}
