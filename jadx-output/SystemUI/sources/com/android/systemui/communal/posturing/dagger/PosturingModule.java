package com.android.systemui.communal.posturing.dagger;

import android.content.Context;
import android.content.res.Resources;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.communal.posturing.data.repository.PosturingRepository;
import javax.inject.Provider;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface PosturingModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final int providePostureDetectionFlatAngleThreshold(Context context) throws Resources.NotFoundException {
            int integer = context.getResources().getInteger(R.integer.config_postureDetectionFlatAngleThreshold);
            if (integer >= 0 && integer < 91) {
                return integer;
            }
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(integer, "config_postureDetectionFlatAngleThreshold must be between 0 and 90 degrees, but was "));
            return 0;
        }

        public final int providePostureDetectionUprightAngleThreshold(Context context) throws Resources.NotFoundException {
            int integer = context.getResources().getInteger(R.integer.config_postureDetectionUprightAngleThreshold);
            if (integer >= 0 && integer < 91) {
                return integer;
            }
            Path$$ExternalSyntheticBUOutline0.m$1((Object) ListPopupWindow$$ExternalSyntheticOutline0.m(integer, "config_postureDetectionUprightAngleThreshold must be between 0 and 90 degrees, but was "));
            return 0;
        }

        public final PosturingRepository providePosturingRepository(Provider provider, Provider provider2) {
            Object obj = provider2.get();
            obj.getClass();
            return (PosturingRepository) obj;
        }
    }
}
