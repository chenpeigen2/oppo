package androidx.profileinstaller;

import android.content.res.AssetManager;
import androidx.profileinstaller.ProfileInstaller;
import java.io.File;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeviceProfileWriter {
    public String mApkName;
    public AssetManager mAssetManager;
    public File mCurProfile;
    public boolean mDeviceSupportsAotProfile;
    public ProfileInstaller.AnonymousClass1 mDiagnostics;
    public ProfileInstaller$$ExternalSyntheticLambda0 mExecutor;
    public DexProfileData[] mProfile;
    public byte[] mTranscodedProfile;

    public final void result(int i, Object obj) {
        this.mDiagnostics.onResultReceived(i, obj);
    }
}
