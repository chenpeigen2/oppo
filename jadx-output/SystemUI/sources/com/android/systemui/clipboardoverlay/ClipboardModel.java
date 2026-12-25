package com.android.systemui.clipboardoverlay;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import android.provider.DeviceConfig;
import android.text.TextUtils;
import android.util.Log;
import android.util.Size;
import android.view.textclassifier.TextLinks;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import java.io.IOException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ClipboardModel {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ClipboardModel";
    private Bitmap _bitmap;
    private final ClipData clipData;
    public final boolean isRemote;
    public final boolean isSensitive;
    private final String source;
    private final CharSequence text;
    private final TextLinks textLinks;
    private final Type type;
    private final Uri uri;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ClipboardModel fromClipData(Context context, ClipboardOverlayUtils clipboardOverlayUtils, ClipData clipData, String str) {
            boolean z;
            PersistableBundle extras;
            ClipDescription description = clipData.getDescription();
            boolean zEquals = false;
            boolean z2 = (description == null || (extras = description.getExtras()) == null) ? false : extras.getBoolean("android.content.extra.IS_SENSITIVE");
            ClipData.Item itemAt = clipData.getItemAt(0);
            itemAt.getClass();
            String mimeType = clipData.getDescription().getMimeTypeCount() == 0 ? null : clipData.getDescription().getMimeType(0);
            Type type = !TextUtils.isEmpty(itemAt.getText()) ? Type.TEXT : itemAt.getUri() != null ? (mimeType == null || !StringsKt__StringsJVMKt.startsWith(mimeType, "image", false)) ? Type.URI : Type.IMAGE : Type.OTHER;
            clipboardOverlayUtils.getClass();
            if (clipData.getDescription().getExtras() == null || !clipData.getDescription().getExtras().getBoolean("android.content.extra.IS_REMOTE_DEVICE")) {
                z = zEquals;
            } else if (Build.isDebuggable() && DeviceConfig.getBoolean("systemui", "clipboard_ignore_remote_copy_source", false)) {
                z = true;
            } else {
                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(context.getResources().getString(R.string.config_remoteCopyPackage));
                if (componentNameUnflattenFromString != null) {
                    zEquals = componentNameUnflattenFromString.getPackageName().equals(str);
                }
                z = zEquals;
            }
            return new ClipboardModel(clipData, str, type, itemAt.getText(), itemAt.getTextLinks(), itemAt.getUri(), z2, z);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type IMAGE;
        public static final Type OTHER;
        public static final Type TEXT;
        public static final Type URI;

        static {
            Type type = new Type("TEXT", 0);
            TEXT = type;
            Type type2 = new Type("IMAGE", 1);
            IMAGE = type2;
            Type type3 = new Type("URI", 2);
            URI = type3;
            Type type4 = new Type("OTHER", 3);
            OTHER = type4;
            Type[] typeArr = {type, type2, type3, type4};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    public ClipboardModel(ClipData clipData, String str, Type type, CharSequence charSequence, TextLinks textLinks, Uri uri, boolean z, boolean z2) {
        this.clipData = clipData;
        this.source = str;
        this.type = type;
        this.text = charSequence;
        this.textLinks = textLinks;
        this.uri = uri;
        this.isSensitive = z;
        this.isRemote = z2;
    }

    public static final ClipboardModel fromClipData(Context context, ClipboardOverlayUtils clipboardOverlayUtils, ClipData clipData, String str) {
        return Companion.fromClipData(context, clipboardOverlayUtils, clipData, str);
    }

    public final ClipData component1() {
        return this.clipData;
    }

    public final String component2() {
        return this.source;
    }

    public final Type component3() {
        return this.type;
    }

    public final CharSequence component4() {
        return this.text;
    }

    public final TextLinks component5() {
        return this.textLinks;
    }

    public final Uri component6() {
        return this.uri;
    }

    public final ClipboardModel copy(ClipData clipData, String str, Type type, CharSequence charSequence, TextLinks textLinks, Uri uri, boolean z, boolean z2) {
        return new ClipboardModel(clipData, str, type, charSequence, textLinks, uri, z, z2);
    }

    public final boolean dataMatches(ClipboardModel clipboardModel) {
        return clipboardModel != null && Intrinsics.areEqual(this.source, clipboardModel.source) && this.type == clipboardModel.type && Intrinsics.areEqual(this.text, clipboardModel.text) && Intrinsics.areEqual(this.uri, clipboardModel.uri) && this.isSensitive == clipboardModel.isSensitive;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClipboardModel)) {
            return false;
        }
        ClipboardModel clipboardModel = (ClipboardModel) obj;
        return Intrinsics.areEqual(this.clipData, clipboardModel.clipData) && Intrinsics.areEqual(this.source, clipboardModel.source) && this.type == clipboardModel.type && Intrinsics.areEqual(this.text, clipboardModel.text) && Intrinsics.areEqual(this.textLinks, clipboardModel.textLinks) && Intrinsics.areEqual(this.uri, clipboardModel.uri) && this.isSensitive == clipboardModel.isSensitive && this.isRemote == clipboardModel.isRemote;
    }

    public final ClipData getClipData() {
        return this.clipData;
    }

    public final String getSource() {
        return this.source;
    }

    public final CharSequence getText() {
        return this.text;
    }

    public final TextLinks getTextLinks() {
        return this.textLinks;
    }

    public final Type getType() {
        return this.type;
    }

    public final Uri getUri() {
        return this.uri;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.clipData.hashCode() * 31, 31, this.source);
        Type type = this.type;
        int iHashCode = (iM + (type == null ? 0 : type.hashCode())) * 31;
        CharSequence charSequence = this.text;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        TextLinks textLinks = this.textLinks;
        int iHashCode3 = (iHashCode2 + (textLinks == null ? 0 : textLinks.hashCode())) * 31;
        Uri uri = this.uri;
        return Boolean.hashCode(this.isRemote) + ChangeSize$$ExternalSyntheticOutline0.m((iHashCode3 + (uri != null ? uri.hashCode() : 0)) * 31, 31, this.isSensitive);
    }

    public final Bitmap loadThumbnail(Context context) throws Resources.NotFoundException {
        if (this._bitmap == null && this.type == Type.IMAGE && this.uri != null) {
            try {
                ClipboardOverlayControllerEx clipboardOverlayControllerEx = ClipboardOverlayUtils.getClipboardOverlayControllerEx();
                context.getResources().getDimensionPixelSize(R.dimen.overlay_x_scale);
                int imagePreviewSize = clipboardOverlayControllerEx.getImagePreviewSize();
                this._bitmap = context.getContentResolver().loadThumbnail(this.uri, new Size(imagePreviewSize, imagePreviewSize * 4), null);
            } catch (IOException e) {
                Log.e(TAG, "Thumbnail loading failed!", e);
            }
        }
        return this._bitmap;
    }

    public String toString() {
        ClipData clipData = this.clipData;
        String str = this.source;
        Type type = this.type;
        CharSequence charSequence = this.text;
        TextLinks textLinks = this.textLinks;
        Uri uri = this.uri;
        StringBuilder sb = new StringBuilder("ClipboardModel(clipData=");
        sb.append(clipData);
        sb.append(", source=");
        sb.append(str);
        sb.append(", type=");
        sb.append(type);
        sb.append(", text=");
        sb.append((Object) charSequence);
        sb.append(", textLinks=");
        sb.append(textLinks);
        sb.append(", uri=");
        sb.append(uri);
        sb.append(", isSensitive=");
        return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", isRemote=", ")", sb, this.isSensitive, this.isRemote);
    }
}
