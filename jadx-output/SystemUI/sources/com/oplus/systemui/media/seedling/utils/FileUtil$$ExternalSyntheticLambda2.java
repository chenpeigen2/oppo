package com.oplus.systemui.media.seedling.utils;

import android.content.ContentProvider;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import com.oplus.pantanal.seedling.file.FileShareHelper;
import com.oplus.systemui.seedlingservice.mediaControl.SeedlingMediaData;
import java.io.File;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class FileUtil$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ Object f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Bitmap bitmapFromIcon;
        switch (this.$r8$classId) {
            case 0:
                String str = this.f$0;
                Context context = this.f$1;
                Bitmap bitmap = (Bitmap) this.f$2;
                FileShareHelper fileShareHelper = FileShareHelper.INSTANCE;
                File defaultShareFileByName = fileShareHelper.getDefaultShareFileByName(str, context);
                FileUtil.saveBitmapToFile(bitmap, defaultShareFileByName);
                if (defaultShareFileByName.exists()) {
                    return ContentProvider.maybeAddUserId(fileShareHelper.getDefaultFileUri(str, context), context.getUserId());
                }
                return null;
            default:
                SeedlingMediaData seedlingMediaData = (SeedlingMediaData) this.f$2;
                Context context2 = this.f$1;
                String str2 = this.f$0;
                Icon iconLoadAppIconToIcon = FileUtil.loadAppIconToIcon(seedlingMediaData.getPackageName(), Integer.valueOf(seedlingMediaData.getUserId()));
                if (iconLoadAppIconToIcon == null || (bitmapFromIcon = FileUtil.getBitmapFromIcon(iconLoadAppIconToIcon)) == null) {
                    return null;
                }
                return FileUtil.convertBitmapToUri(context2, bitmapFromIcon, str2);
        }
    }
}
