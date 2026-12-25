package androidx.emoji2.text;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.util.Log;
import androidx.core.provider.FontRequest;
import androidx.core.util.Preconditions;
import androidx.emoji2.text.FontRequestEmojiCompatConfig;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class DefaultEmojiCompatConfig {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultEmojiCompatConfigFactory {
        public final DefaultEmojiCompatConfigHelper mHelper = getHelperForApi();

        private static DefaultEmojiCompatConfigHelper getHelperForApi() {
            return new DefaultEmojiCompatConfigHelper_API28();
        }

        public final FontRequest generateFontRequestFrom(ProviderInfo providerInfo, PackageManager packageManager) {
            String str = providerInfo.authority;
            String str2 = providerInfo.packageName;
            ((DefaultEmojiCompatConfigHelper_API28) this.mHelper).getClass();
            Signature[] signatureArr = packageManager.getPackageInfo(str2, 64).signatures;
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArr) {
                arrayList.add(signature.toByteArray());
            }
            return new FontRequest(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList), null, null);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class DefaultEmojiCompatConfigHelper {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultEmojiCompatConfigHelper_API28 extends DefaultEmojiCompatConfigHelper {
    }

    public static FontRequestEmojiCompatConfig create(Context context) {
        ProviderInfo providerInfo;
        FontRequest fontRequestGenerateFontRequestFrom;
        ApplicationInfo applicationInfo;
        DefaultEmojiCompatConfigFactory defaultEmojiCompatConfigFactory = new DefaultEmojiCompatConfigFactory();
        PackageManager packageManager = context.getPackageManager();
        Preconditions.checkNotNull(packageManager, "Package manager required to locate emoji font provider");
        Intent intent = new Intent("androidx.content.action.LOAD_EMOJI_FONT");
        defaultEmojiCompatConfigFactory.mHelper.getClass();
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(intent, 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            fontRequestGenerateFontRequestFrom = null;
        } else {
            try {
                fontRequestGenerateFontRequestFrom = defaultEmojiCompatConfigFactory.generateFontRequestFrom(providerInfo, packageManager);
            } catch (PackageManager.NameNotFoundException e) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e);
            }
        }
        if (fontRequestGenerateFontRequestFrom == null) {
            return null;
        }
        FontRequestEmojiCompatConfig.FontRequestMetadataLoader fontRequestMetadataLoader = new FontRequestEmojiCompatConfig.FontRequestMetadataLoader();
        fontRequestMetadataLoader.mLock = new Object();
        fontRequestMetadataLoader.mContext = context.getApplicationContext();
        fontRequestMetadataLoader.mRequest = fontRequestGenerateFontRequestFrom;
        fontRequestMetadataLoader.mFontProviderHelper = FontRequestEmojiCompatConfig.DEFAULT_FONTS_CONTRACT;
        VarHandle.storeStoreFence();
        return new FontRequestEmojiCompatConfig(fontRequestMetadataLoader);
    }
}
