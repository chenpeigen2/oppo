package androidx.compose.foundation.text;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.provider.Settings;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BasicSecureTextField_androidKt$DefaultContentResolverForSecureTextField$1$1 implements ContentResolverForSecureTextField {
    public /* synthetic */ ContentResolver $contentResolver;

    @Override // androidx.compose.foundation.text.ContentResolverForSecureTextField
    public boolean getShowPassword() {
        try {
            return Settings.System.getInt(this.$contentResolver, "show_password") > 0;
        } catch (Exception e) {
            Log.w("BasicSecureTextField", "Failed to fetch show password setting, using value: true", e);
            return true;
        }
    }

    @Override // androidx.compose.foundation.text.ContentResolverForSecureTextField
    public final void registerContentObserver(Uri uri, boolean z, ContentObserver contentObserver) {
        this.$contentResolver.registerContentObserver(uri, z, contentObserver);
    }

    @Override // androidx.compose.foundation.text.ContentResolverForSecureTextField
    public final void unregisterContentObserver(ContentObserver contentObserver) {
        this.$contentResolver.unregisterContentObserver(contentObserver);
    }
}
