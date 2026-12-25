package androidx.core.provider;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import androidx.collection.LruCache;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.graphics.TypefaceCompat;
import androidx.tracing.Trace;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class FontProvider {
    public static final LruCache sProviderCache = new LruCache(2);
    public static final FontProvider$$ExternalSyntheticLambda0 sByteArrayComparator = new FontProvider$$ExternalSyntheticLambda0();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ProviderCacheKey {
        public String mAuthority;
        public List mCertificates;
        public String mPackageName;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ProviderCacheKey)) {
                return false;
            }
            ProviderCacheKey providerCacheKey = (ProviderCacheKey) obj;
            return Objects.equals(this.mAuthority, providerCacheKey.mAuthority) && Objects.equals(this.mPackageName, providerCacheKey.mPackageName) && Objects.equals(this.mCertificates, providerCacheKey.mCertificates);
        }

        public final int hashCode() {
            return Objects.hash(this.mAuthority, this.mPackageName, this.mCertificates);
        }
    }

    public static FontsContractCompat$FontFamilyResult getFontFamilyResult(Context context, List list) {
        Trace.beginSection("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                FontRequest fontRequest = (FontRequest) list.get(i);
                String systemFont = fontRequest.getSystemFont();
                Typeface systemFontFamily = TypefaceCompat.getSystemFontFamily(systemFont);
                if (systemFontFamily == null || TypefaceCompat.guessPrimaryFont(systemFontFamily) == null) {
                    ProviderInfo provider = getProvider(context.getPackageManager(), fontRequest, context.getResources());
                    if (provider == null) {
                        FontsContractCompat$FontFamilyResult fontsContractCompat$FontFamilyResult = new FontsContractCompat$FontFamilyResult();
                        fontsContractCompat$FontFamilyResult.mStatusCode = 1;
                        fontsContractCompat$FontFamilyResult.mFonts = Collections.singletonList(null);
                        VarHandle.storeStoreFence();
                        return fontsContractCompat$FontFamilyResult;
                    }
                    arrayList.add(query(context, fontRequest, provider.authority));
                } else {
                    String variationSettings = fontRequest.getVariationSettings();
                    FontsContractCompat$FontInfo fontsContractCompat$FontInfo = new FontsContractCompat$FontInfo();
                    fontsContractCompat$FontInfo.mUri = new Uri.Builder().scheme("systemfont").authority(systemFont).build();
                    fontsContractCompat$FontInfo.mTtcIndex = 0;
                    fontsContractCompat$FontInfo.mWeight = 400;
                    fontsContractCompat$FontInfo.mItalic = false;
                    fontsContractCompat$FontInfo.mVariationSettings = variationSettings;
                    fontsContractCompat$FontInfo.mResultCode = 0;
                    arrayList.add(new FontsContractCompat$FontInfo[]{fontsContractCompat$FontInfo});
                }
            }
            FontsContractCompat$FontFamilyResult fontsContractCompat$FontFamilyResult2 = new FontsContractCompat$FontFamilyResult();
            fontsContractCompat$FontFamilyResult2.mStatusCode = 0;
            fontsContractCompat$FontFamilyResult2.mFonts = arrayList;
            VarHandle.storeStoreFence();
            return fontsContractCompat$FontFamilyResult2;
        } finally {
            android.os.Trace.endSection();
        }
    }

    public static ProviderInfo getProvider(PackageManager packageManager, FontRequest fontRequest, Resources resources) {
        FontProvider$$ExternalSyntheticLambda0 fontProvider$$ExternalSyntheticLambda0 = sByteArrayComparator;
        LruCache lruCache = sProviderCache;
        Trace.beginSection("FontProvider.getProvider");
        try {
            List<List<byte[]>> certificates = fontRequest.getCertificates() != null ? fontRequest.getCertificates() : FontResourcesParserCompat.readCerts(resources, fontRequest.getCertificatesArrayResId());
            String providerAuthority = fontRequest.getProviderAuthority();
            String providerPackage = fontRequest.getProviderPackage();
            ProviderCacheKey providerCacheKey = new ProviderCacheKey();
            providerCacheKey.mAuthority = providerAuthority;
            providerCacheKey.mPackageName = providerPackage;
            providerCacheKey.mCertificates = certificates;
            ProviderInfo providerInfo = (ProviderInfo) lruCache.get(providerCacheKey);
            if (providerInfo != null) {
                return providerInfo;
            }
            String providerAuthority2 = fontRequest.getProviderAuthority();
            ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(providerAuthority2, 0);
            if (providerInfoResolveContentProvider == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: " + providerAuthority2);
            }
            if (!providerInfoResolveContentProvider.packageName.equals(fontRequest.getProviderPackage())) {
                throw new PackageManager.NameNotFoundException("Found content provider " + providerAuthority2 + ", but package was not " + fontRequest.getProviderPackage());
            }
            Signature[] signatureArr = packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures;
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArr) {
                arrayList.add(signature.toByteArray());
            }
            Collections.sort(arrayList, fontProvider$$ExternalSyntheticLambda0);
            for (int i = 0; i < certificates.size(); i++) {
                ArrayList arrayList2 = new ArrayList(certificates.get(i));
                Collections.sort(arrayList2, fontProvider$$ExternalSyntheticLambda0);
                if (arrayList.size() == arrayList2.size()) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                            break;
                        }
                    }
                    lruCache.put(providerCacheKey, providerInfoResolveContentProvider);
                    return providerInfoResolveContentProvider;
                }
            }
            android.os.Trace.endSection();
            return null;
        } finally {
            android.os.Trace.endSection();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.core.provider.FontsContractCompat$FontInfo[] query(android.content.Context r17, androidx.core.provider.FontRequest r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.provider.FontProvider.query(android.content.Context, androidx.core.provider.FontRequest, java.lang.String):androidx.core.provider.FontsContractCompat$FontInfo[]");
    }
}
