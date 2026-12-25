package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import androidx.media3.common.MediaItem;
import com.google.common.base.Function;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaItem$LocalConfiguration$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ int $r8$classId;

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Bundle bundle = (Bundle) obj;
                int i = bundle.getInt(StreamKey.FIELD_PERIOD_INDEX, 0);
                int i2 = bundle.getInt(StreamKey.FIELD_GROUP_INDEX, 0);
                int i3 = bundle.getInt(StreamKey.FIELD_STREAM_INDEX, 0);
                StreamKey streamKey = new StreamKey();
                streamKey.periodIndex = i;
                streamKey.groupIndex = i2;
                streamKey.streamIndex = i3;
                VarHandle.storeStoreFence();
                return streamKey;
            case 1:
                Bundle bundle2 = (Bundle) obj;
                Uri uri = (Uri) bundle2.getParcelable(MediaItem.SubtitleConfiguration.FIELD_URI);
                uri.getClass();
                String string = bundle2.getString(MediaItem.SubtitleConfiguration.FIELD_MIME_TYPE);
                String string2 = bundle2.getString(MediaItem.SubtitleConfiguration.FIELD_LANGUAGE);
                int i4 = bundle2.getInt(MediaItem.SubtitleConfiguration.FIELD_SELECTION_FLAGS, 0);
                int i5 = bundle2.getInt(MediaItem.SubtitleConfiguration.FIELD_ROLE_FLAGS, 0);
                String string3 = bundle2.getString(MediaItem.SubtitleConfiguration.FIELD_LABEL);
                String string4 = bundle2.getString(MediaItem.SubtitleConfiguration.FIELD_ID);
                MediaItem.SubtitleConfiguration.Builder builder = new MediaItem.SubtitleConfiguration.Builder();
                builder.uri = uri;
                MediaItem.SubtitleConfiguration.Builder id = builder.setMimeType(string).setLanguage(string2).setSelectionFlags(i4).setRoleFlags(i5).setLabel(string3).setId(string4);
                id.getClass();
                return new MediaItem.SubtitleConfiguration(id);
            case 2:
                StreamKey streamKey2 = (StreamKey) obj;
                streamKey2.getClass();
                Bundle bundle3 = new Bundle();
                int i6 = streamKey2.periodIndex;
                if (i6 != 0) {
                    bundle3.putInt(StreamKey.FIELD_PERIOD_INDEX, i6);
                }
                int i7 = streamKey2.groupIndex;
                if (i7 != 0) {
                    bundle3.putInt(StreamKey.FIELD_GROUP_INDEX, i7);
                }
                int i8 = streamKey2.streamIndex;
                if (i8 != 0) {
                    bundle3.putInt(StreamKey.FIELD_STREAM_INDEX, i8);
                }
                return bundle3;
            default:
                MediaItem.SubtitleConfiguration subtitleConfiguration = (MediaItem.SubtitleConfiguration) obj;
                subtitleConfiguration.getClass();
                Bundle bundle4 = new Bundle();
                bundle4.putParcelable(MediaItem.SubtitleConfiguration.FIELD_URI, subtitleConfiguration.uri);
                String str = subtitleConfiguration.mimeType;
                if (str != null) {
                    bundle4.putString(MediaItem.SubtitleConfiguration.FIELD_MIME_TYPE, str);
                }
                String str2 = subtitleConfiguration.language;
                if (str2 != null) {
                    bundle4.putString(MediaItem.SubtitleConfiguration.FIELD_LANGUAGE, str2);
                }
                int i9 = subtitleConfiguration.selectionFlags;
                if (i9 != 0) {
                    bundle4.putInt(MediaItem.SubtitleConfiguration.FIELD_SELECTION_FLAGS, i9);
                }
                int i10 = subtitleConfiguration.roleFlags;
                if (i10 != 0) {
                    bundle4.putInt(MediaItem.SubtitleConfiguration.FIELD_ROLE_FLAGS, i10);
                }
                String str3 = subtitleConfiguration.label;
                if (str3 != null) {
                    bundle4.putString(MediaItem.SubtitleConfiguration.FIELD_LABEL, str3);
                }
                String str4 = subtitleConfiguration.id;
                if (str4 != null) {
                    bundle4.putString(MediaItem.SubtitleConfiguration.FIELD_ID, str4);
                }
                return bundle4;
        }
    }
}
