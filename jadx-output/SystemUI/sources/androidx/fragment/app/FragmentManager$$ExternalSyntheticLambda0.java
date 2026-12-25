package androidx.fragment.app;

import android.content.res.Configuration;
import androidx.core.app.MultiWindowModeChangedInfo;
import androidx.core.app.PictureInPictureModeChangedInfo;
import androidx.core.util.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FragmentManager$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FragmentManagerImpl f$0;

    public /* synthetic */ FragmentManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.core.util.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        FragmentManagerImpl fragmentManagerImpl = this.f$0;
        switch (i) {
            case 0:
                Configuration configuration = (Configuration) obj;
                if (fragmentManagerImpl.isParentAdded()) {
                    fragmentManagerImpl.dispatchConfigurationChanged(configuration, false);
                    break;
                }
                break;
            case 1:
                Integer num = (Integer) obj;
                if (fragmentManagerImpl.isParentAdded() && num.intValue() == 80) {
                    fragmentManagerImpl.dispatchLowMemory(false);
                    break;
                }
                break;
            case 2:
                MultiWindowModeChangedInfo multiWindowModeChangedInfo = (MultiWindowModeChangedInfo) obj;
                if (fragmentManagerImpl.isParentAdded()) {
                    fragmentManagerImpl.dispatchMultiWindowModeChanged(multiWindowModeChangedInfo.isInMultiWindowMode, false);
                    break;
                }
                break;
            default:
                PictureInPictureModeChangedInfo pictureInPictureModeChangedInfo = (PictureInPictureModeChangedInfo) obj;
                if (fragmentManagerImpl.isParentAdded()) {
                    fragmentManagerImpl.dispatchPictureInPictureModeChanged(pictureInPictureModeChangedInfo.isInPictureInPictureMode, false);
                    break;
                }
                break;
        }
    }
}
