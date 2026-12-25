package com.android.systemui.people;

import android.app.PendingIntent;
import android.app.people.ConversationStatus;
import android.app.people.PeopleSpaceTile;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Bundle;
import android.os.UserHandle;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.IconDrawableFactory;
import android.util.Log;
import android.util.Pair;
import android.util.SizeF;
import android.view.ContextThemeWrapper;
import android.widget.RemoteViews;
import android.widget.TextView;
import androidx.core.graphics.drawable.RoundedBitmapDrawable21;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import androidx.core.math.MathUtils;
import com.android.internal.annotations.VisibleForTesting;
import com.android.launcher3.icons.FastBitmapDrawable;
import com.android.settingslib.Utils;
import com.android.systemui.R;
import com.android.systemui.people.widget.LaunchConversationActivity;
import com.android.systemui.people.widget.PeopleTileKey;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PeopleTileViewHelper {
    public int mAppWidgetId;
    public Context mContext;
    public float mDensity;
    public int mHeight;
    public NumberFormat mIntegerFormat;
    public boolean mIsLeftToRight;
    public PeopleTileKey mKey;
    public int mLayoutSize;
    public Locale mLocale;
    public int mMediumVerticalPadding;
    public PeopleSpaceTile mTile;
    public int mWidth;
    public static final Pattern DOUBLE_EXCLAMATION_PATTERN = Pattern.compile("[!][!]+");
    public static final Pattern DOUBLE_QUESTION_PATTERN = Pattern.compile("[?][?]+");
    public static final Pattern ANY_DOUBLE_MARK_PATTERN = Pattern.compile("[!?][!?]+");
    public static final Pattern MIXED_MARK_PATTERN = Pattern.compile("![?].*|.*[?]!");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RemoteViewsAndSizes {
        public int mAvatarSize;
        public RemoteViews mRemoteViews;
    }

    public static RemoteViews $r8$lambda$OfILroGZtyAfn0VhZPtqmFzh6e0(Context context, PeopleSpaceTile peopleSpaceTile, int i, PeopleTileKey peopleTileKey, SizeF sizeF) {
        int width = (int) sizeF.getWidth();
        int height = (int) sizeF.getHeight();
        PeopleTileViewHelper peopleTileViewHelper = new PeopleTileViewHelper();
        peopleTileViewHelper.mContext = context;
        peopleTileViewHelper.mTile = peopleSpaceTile;
        peopleTileViewHelper.mKey = peopleTileKey;
        peopleTileViewHelper.mAppWidgetId = i;
        peopleTileViewHelper.mDensity = context.getResources().getDisplayMetrics().density;
        peopleTileViewHelper.mWidth = width;
        peopleTileViewHelper.mHeight = height;
        peopleTileViewHelper.mLayoutSize = peopleTileViewHelper.getLayoutSize();
        peopleTileViewHelper.mIsLeftToRight = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 0;
        return peopleTileViewHelper.getViews();
    }

    public static RemoteViews createRemoteViews(Context context, PeopleSpaceTile peopleSpaceTile, int i, Bundle bundle, PeopleTileKey peopleTileKey) {
        float f = context.getResources().getDisplayMetrics().density;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("appWidgetSizes");
        if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
            int dimension = (int) (context.getResources().getDimension(R.dimen.default_width) / f);
            int dimension2 = (int) (context.getResources().getDimension(R.dimen.default_height) / f);
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(new SizeF(bundle.getInt("appWidgetMinWidth", dimension), bundle.getInt("appWidgetMaxHeight", dimension2)));
            arrayList.add(new SizeF(bundle.getInt("appWidgetMaxWidth", dimension), bundle.getInt("appWidgetMinHeight", dimension2)));
            parcelableArrayList = arrayList;
        }
        Stream streamDistinct = parcelableArrayList.stream().distinct();
        Function functionIdentity = Function.identity();
        PeopleTileViewHelper$$ExternalSyntheticLambda0 peopleTileViewHelper$$ExternalSyntheticLambda0 = new PeopleTileViewHelper$$ExternalSyntheticLambda0();
        peopleTileViewHelper$$ExternalSyntheticLambda0.f$0 = context;
        peopleTileViewHelper$$ExternalSyntheticLambda0.f$1 = peopleSpaceTile;
        peopleTileViewHelper$$ExternalSyntheticLambda0.f$2 = i;
        peopleTileViewHelper$$ExternalSyntheticLambda0.f$3 = peopleTileKey;
        VarHandle.storeStoreFence();
        return new RemoteViews((Map<SizeF, RemoteViews>) streamDistinct.collect(Collectors.toMap(functionIdentity, peopleTileViewHelper$$ExternalSyntheticLambda0)));
    }

    private int getEmptyLayout() {
        int i = this.mLayoutSize;
        return i != 1 ? i != 2 ? getLayoutSmallByHeight() : R.layout.people_tile_large_empty : R.layout.people_tile_medium_empty;
    }

    private int getLayoutForContent() {
        int i = this.mLayoutSize;
        return i != 1 ? i != 2 ? getLayoutSmallByHeight() : R.layout.people_tile_large_with_status_content : R.layout.people_tile_medium_with_content;
    }

    private int getLayoutForNotificationContent() {
        int i = this.mLayoutSize;
        return i != 1 ? i != 2 ? getLayoutSmallByHeight() : R.layout.people_tile_large_with_notification_content : R.layout.people_tile_medium_with_content;
    }

    private int getLayoutSize() {
        int i = this.mWidth;
        int i2 = this.mHeight;
        if (i2 >= getSizeInDp(R.dimen.required_height_for_large) && i >= getSizeInDp(R.dimen.required_width_for_large)) {
            return 2;
        }
        if (i2 < getSizeInDp(R.dimen.required_height_for_medium) || i < getSizeInDp(R.dimen.required_width_for_medium)) {
            return 0;
        }
        this.mMediumVerticalPadding = Math.max(4, Math.min(Math.floorDiv(i2 - (getLineHeightFromResource(R.dimen.name_text_size_for_medium_content) + (getSizeInDp(R.dimen.avatar_size_for_medium) + 4)), 2), 16));
        return 1;
    }

    private int getLayoutSmallByHeight() {
        return this.mHeight >= getSizeInDp(R.dimen.required_height_for_medium) ? R.layout.people_tile_small : R.layout.people_tile_small_horizontal;
    }

    public static Bitmap getPersonIconBitmap(Context context, int i, boolean z, Icon icon, String str, int i2, boolean z2, boolean z3) {
        Drawable badgedIcon;
        FastBitmapDrawable badgedIcon2;
        if (icon == null) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    badgedIcon2 = Utils.getBadgedIcon(context, context.getPackageManager().getApplicationInfoAsUser(str, 128, i2));
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("PeopleTileView", "Unable to get app info for package " + str, e);
                }
                icon = badgedIcon2 == null ? null : Icon.createWithBitmap(PeopleSpaceUtils.convertDrawableToBitmap(badgedIcon2));
            }
        }
        if (icon == null) {
            Drawable drawableMutate = context.getDrawable(R.drawable.ic_avatar_with_badge).mutate();
            drawableMutate.setColorFilter(FastBitmapDrawable.getDisabledColorFilter());
            return PeopleSpaceUtils.convertDrawableToBitmap(drawableMutate);
        }
        PackageManager packageManager = context.getPackageManager();
        IconDrawableFactory.newInstance(context, false);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, android.R.style.Theme.DeviceDefault.DayNight);
        float f = i;
        int i3 = (int) (contextThemeWrapper.getResources().getDisplayMetrics().density * f);
        float f2 = contextThemeWrapper.getResources().getDisplayMetrics().density;
        float f3 = f * f2;
        int color = contextThemeWrapper.getColor(R.color.important_conversation);
        int defaultColor = Utils.getColorAttr(android.R.^attr-private.closeItemLayout, contextThemeWrapper).getDefaultColor();
        RoundedBitmapDrawable21 roundedBitmapDrawable21Create = RoundedBitmapDrawableFactory.create(context.getResources(), icon.getBitmap());
        try {
            badgedIcon = Utils.getBadgedIcon(contextThemeWrapper, packageManager.getApplicationInfoAsUser(str, 128, i2));
        } catch (PackageManager.NameNotFoundException e2) {
            Drawable defaultActivityIcon = packageManager.getDefaultActivityIcon();
            Log.e("PeopleStoryIconFactory", "Unable to get app info for package " + str, e2);
            badgedIcon = defaultActivityIcon;
        }
        PeopleStoryIconFactory$PeopleStoryIconDrawable peopleStoryIconFactory$PeopleStoryIconDrawable = new PeopleStoryIconFactory$PeopleStoryIconDrawable();
        roundedBitmapDrawable21Create.setCircular(true);
        peopleStoryIconFactory$PeopleStoryIconDrawable.mAvatar = roundedBitmapDrawable21Create;
        peopleStoryIconFactory$PeopleStoryIconDrawable.mBadgeIcon = badgedIcon;
        peopleStoryIconFactory$PeopleStoryIconDrawable.mIconSize = i3;
        peopleStoryIconFactory$PeopleStoryIconDrawable.mShowImportantRing = z2;
        Paint paint = new Paint();
        peopleStoryIconFactory$PeopleStoryIconDrawable.mPriorityRingPaint = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setColor(color);
        peopleStoryIconFactory$PeopleStoryIconDrawable.mShowStoryRing = z;
        Paint paint2 = new Paint();
        peopleStoryIconFactory$PeopleStoryIconDrawable.mStoryPaint = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(defaultColor);
        peopleStoryIconFactory$PeopleStoryIconDrawable.mFullIconSize = f3;
        peopleStoryIconFactory$PeopleStoryIconDrawable.mDensity = f2;
        if (z3) {
            peopleStoryIconFactory$PeopleStoryIconDrawable.setColorFilter(FastBitmapDrawable.getDisabledColorFilter());
        }
        return PeopleSpaceUtils.convertDrawableToBitmap(peopleStoryIconFactory$PeopleStoryIconDrawable);
    }

    private int getViewForDndRemoteViews() {
        int i = this.mLayoutSize;
        return i != 1 ? i != 2 ? getLayoutSmallByHeight() : R.layout.people_tile_with_suppression_detail_content_vertical : R.layout.people_tile_with_suppression_detail_content_horizontal;
    }

    private RemoteViews getViewForTile() throws Resources.NotFoundException {
        List listAsList;
        RemoteViews remoteViews;
        String string;
        int i = this.mLayoutSize;
        PeopleSpaceTile peopleSpaceTile = this.mTile;
        if (peopleSpaceTile == null || peopleSpaceTile.isPackageSuspended() || this.mTile.isUserQuieted()) {
            PeopleSpaceTile peopleSpaceTile2 = this.mTile;
            RemoteViews remoteViews2 = (peopleSpaceTile2 == null || !peopleSpaceTile2.isUserQuieted()) ? new RemoteViews(this.mContext.getPackageName(), R.layout.people_tile_suppressed_layout) : new RemoteViews(this.mContext.getPackageName(), R.layout.people_tile_work_profile_quiet_layout);
            Drawable drawableMutate = this.mContext.getDrawable(R.drawable.ic_conversation_icon).mutate();
            drawableMutate.setColorFilter(FastBitmapDrawable.getDisabledColorFilter());
            remoteViews2.setImageViewBitmap(R.id.icon, PeopleSpaceUtils.convertDrawableToBitmap(drawableMutate));
            return remoteViews2;
        }
        if (isDndBlockingTileData(this.mTile)) {
            return createDndRemoteViews().mRemoteViews;
        }
        if (Objects.equals(this.mTile.getNotificationCategory(), "missed_call")) {
            RemoteViews viewForContentLayout = setViewForContentLayout(new RemoteViews(this.mContext.getPackageName(), getLayoutForContent()));
            setPredefinedIconVisible(viewForContentLayout);
            viewForContentLayout.setViewVisibility(R.id.text_content, 0);
            viewForContentLayout.setViewVisibility(R.id.messages_count, 8);
            setMaxLines(viewForContentLayout, false);
            CharSequence notificationContent = this.mTile.getNotificationContent();
            viewForContentLayout.setTextViewText(R.id.text_content, notificationContent);
            viewForContentLayout.setContentDescription(i == 0 ? R.id.predefined_icon : R.id.text_content, this.mContext.getString(R.string.new_notification_text_content_description, this.mTile.getUserName(), notificationContent));
            viewForContentLayout.setColorAttr(R.id.text_content, "setTextColor", android.R.attr.colorError);
            viewForContentLayout.setColorAttr(R.id.predefined_icon, "setColorFilter", android.R.attr.colorError);
            viewForContentLayout.setImageViewResource(R.id.predefined_icon, R.drawable.ic_phone_missed);
            if (i == 2) {
                viewForContentLayout.setInt(R.id.content, "setGravity", 80);
                viewForContentLayout.setViewLayoutHeightDimen(R.id.predefined_icon, R.dimen.larger_predefined_icon);
                viewForContentLayout.setViewLayoutWidthDimen(R.id.predefined_icon, R.dimen.larger_predefined_icon);
            }
            setAvailabilityDotPadding(viewForContentLayout, R.dimen.availability_dot_notification_padding);
            return viewForContentLayout;
        }
        String string2 = null;
        if (this.mTile.getNotificationKey() == null) {
            if (this.mTile.getStatuses() == null) {
                listAsList = Arrays.asList(new ConversationStatus[0]);
            } else {
                Stream stream = this.mTile.getStatuses().stream();
                PeopleTileViewHelper$$ExternalSyntheticLambda3 peopleTileViewHelper$$ExternalSyntheticLambda3 = new PeopleTileViewHelper$$ExternalSyntheticLambda3();
                peopleTileViewHelper$$ExternalSyntheticLambda3.f$0 = this;
                VarHandle.storeStoreFence();
                listAsList = (List) stream.filter(peopleTileViewHelper$$ExternalSyntheticLambda3).collect(Collectors.toList());
            }
            Optional optionalFindFirst = listAsList.stream().filter(new PeopleTileViewHelper$$ExternalSyntheticLambda1(2)).findFirst();
            ConversationStatus conversationStatusBuild = optionalFindFirst.isPresent() ? (ConversationStatus) optionalFindFirst.get() : !TextUtils.isEmpty(this.mTile.getBirthdayText()) ? new ConversationStatus.Builder(this.mTile.getId(), 1).build() : null;
            if (conversationStatusBuild != null) {
                return createStatusRemoteViews(conversationStatusBuild);
            }
            if (!listAsList.isEmpty()) {
                return createStatusRemoteViews((ConversationStatus) listAsList.stream().max(Comparator.comparing(new PeopleTileViewHelper$$ExternalSyntheticLambda4())).get());
            }
            RemoteViews remoteViews3 = new RemoteViews(this.mContext.getPackageName(), getEmptyLayout());
            remoteViews3.setInt(R.id.name, "setMaxLines", 1);
            if (i == 0) {
                remoteViews3.setViewVisibility(R.id.name, 0);
                remoteViews3.setViewVisibility(R.id.predefined_icon, 8);
                remoteViews3.setViewVisibility(R.id.messages_count, 8);
            }
            if (this.mTile.getUserName() != null) {
                remoteViews3.setTextViewText(R.id.name, this.mTile.getUserName());
            }
            Context context = this.mContext;
            long lastInteractionTimestamp = this.mTile.getLastInteractionTimestamp();
            if (lastInteractionTimestamp == 0) {
                Log.e("PeopleTileView", "Could not get valid last interaction");
            } else {
                Duration durationOfMillis = Duration.ofMillis(System.currentTimeMillis() - lastInteractionTimestamp);
                if (durationOfMillis.toDays() > 1) {
                    string2 = durationOfMillis.toDays() < 7 ? context.getString(R.string.days_timestamp, Long.valueOf(durationOfMillis.toDays())) : durationOfMillis.toDays() == 7 ? context.getString(R.string.one_week_timestamp) : durationOfMillis.toDays() < 14 ? context.getString(R.string.over_one_week_timestamp) : durationOfMillis.toDays() == 14 ? context.getString(R.string.two_weeks_timestamp) : context.getString(R.string.over_two_weeks_timestamp);
                }
            }
            if (string2 != null) {
                remoteViews3.setViewVisibility(R.id.last_interaction, 0);
                remoteViews3.setTextViewText(R.id.last_interaction, string2);
                return remoteViews3;
            }
            remoteViews3.setViewVisibility(R.id.last_interaction, 8);
            if (i == 1) {
                remoteViews3.setInt(R.id.name, "setMaxLines", 3);
            }
            return remoteViews3;
        }
        RemoteViews viewForContentLayout2 = setViewForContentLayout(new RemoteViews(this.mContext.getPackageName(), getLayoutForNotificationContent()));
        CharSequence notificationSender = this.mTile.getNotificationSender();
        Uri notificationDataUri = this.mTile.getNotificationDataUri();
        if (notificationDataUri != null) {
            String string3 = this.mContext.getString(R.string.new_notification_image_content_description, this.mTile.getUserName());
            viewForContentLayout2.setContentDescription(R.id.image, string3);
            viewForContentLayout2.setViewVisibility(R.id.image, 0);
            viewForContentLayout2.setViewVisibility(R.id.text_content, 8);
            try {
                ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(this.mContext.getContentResolver(), notificationDataUri);
                PeopleTileViewHelper$$ExternalSyntheticLambda5 peopleTileViewHelper$$ExternalSyntheticLambda5 = new PeopleTileViewHelper$$ExternalSyntheticLambda5();
                peopleTileViewHelper$$ExternalSyntheticLambda5.f$0 = this;
                VarHandle.storeStoreFence();
                viewForContentLayout2.setImageViewBitmap(R.id.image, PeopleSpaceUtils.convertDrawableToBitmap(ImageDecoder.decodeDrawable(sourceCreateSource, peopleTileViewHelper$$ExternalSyntheticLambda5)));
            } catch (IOException | SecurityException e) {
                PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("Could not decode image: ", "PeopleTileView", e);
                viewForContentLayout2.setTextViewText(R.id.text_content, string3);
                viewForContentLayout2.setViewVisibility(R.id.text_content, 0);
                viewForContentLayout2.setViewVisibility(R.id.image, 8);
            }
            remoteViews = viewForContentLayout2;
        } else {
            setMaxLines(viewForContentLayout2, !TextUtils.isEmpty(notificationSender));
            CharSequence notificationContent2 = this.mTile.getNotificationContent();
            viewForContentLayout2.setContentDescription(i == 0 ? R.id.predefined_icon : R.id.text_content, this.mContext.getString(R.string.new_notification_text_content_description, notificationSender != null ? notificationSender : this.mTile.getUserName(), notificationContent2));
            CharSequence doubleEmoji = getDoubleEmoji(notificationContent2);
            if (TextUtils.isEmpty(doubleEmoji)) {
                CharSequence doublePunctuation = getDoublePunctuation(notificationContent2);
                setEmojiBackground(viewForContentLayout2, null);
                setPunctuationBackground(viewForContentLayout2, doublePunctuation);
            } else {
                setEmojiBackground(viewForContentLayout2, doubleEmoji);
                setPunctuationBackground(viewForContentLayout2, null);
            }
            viewForContentLayout2.setColorAttr(R.id.text_content, "setTextColor", android.R.attr.textColorPrimary);
            viewForContentLayout2.setTextViewText(R.id.text_content, this.mTile.getNotificationContent());
            if (i == 2) {
                viewForContentLayout2.setViewPadding(R.id.name, 0, 0, 0, this.mContext.getResources().getDimensionPixelSize(R.dimen.above_notification_text_padding));
                remoteViews = viewForContentLayout2;
            } else {
                remoteViews = viewForContentLayout2;
            }
            remoteViews.setViewVisibility(R.id.image, 8);
            remoteViews.setImageViewResource(R.id.predefined_icon, R.drawable.ic_message);
        }
        if (this.mTile.getMessagesCount() > 1) {
            if (i == 1) {
                int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.before_messages_count_padding);
                boolean z = this.mIsLeftToRight;
                remoteViews.setViewPadding(R.id.name, z ? 0 : dimensionPixelSize, 0, z ? dimensionPixelSize : 0, 0);
            }
            remoteViews.setViewVisibility(R.id.messages_count, 0);
            remoteViews.setColorAttr(R.id.messages_count, "setTextColor", android.R.^attr-private.pointerIconZoomOut);
            int messagesCount = this.mTile.getMessagesCount();
            Context context2 = this.mContext;
            if (messagesCount >= 6) {
                string = context2.getResources().getString(R.string.messages_count_overflow_indicator, 6);
            } else {
                Locale locale = context2.getResources().getConfiguration().getLocales().get(0);
                if (!locale.equals(this.mLocale)) {
                    this.mLocale = locale;
                    this.mIntegerFormat = NumberFormat.getIntegerInstance(locale);
                }
                string = this.mIntegerFormat.format(messagesCount);
            }
            remoteViews.setTextViewText(R.id.messages_count, string);
            if (i == 0) {
                remoteViews.setViewVisibility(R.id.predefined_icon, 8);
            }
        }
        if (TextUtils.isEmpty(notificationSender)) {
            remoteViews.setViewVisibility(R.id.subtext, 8);
        } else {
            remoteViews.setViewVisibility(R.id.subtext, 0);
            remoteViews.setTextViewText(R.id.subtext, notificationSender);
        }
        setAvailabilityDotPadding(remoteViews, R.dimen.availability_dot_notification_padding);
        return remoteViews;
    }

    public static boolean isDndBlockingTileData(PeopleSpaceTile peopleSpaceTile) {
        if (peopleSpaceTile == null) {
            return false;
        }
        int notificationPolicyState = peopleSpaceTile.getNotificationPolicyState();
        if ((notificationPolicyState & 1) != 0) {
            return false;
        }
        if ((notificationPolicyState & 4) != 0 && peopleSpaceTile.isImportantConversation()) {
            return false;
        }
        if ((notificationPolicyState & 8) != 0 && peopleSpaceTile.getContactAffinity() == 1.0f) {
            return false;
        }
        if ((notificationPolicyState & 16) == 0 || !(peopleSpaceTile.getContactAffinity() == 0.5f || peopleSpaceTile.getContactAffinity() == 1.0f)) {
            return !peopleSpaceTile.canBypassDnd();
        }
        return false;
    }

    public static void setEmojiBackground(RemoteViews remoteViews, CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            remoteViews.setViewVisibility(R.id.emojis, 8);
            return;
        }
        remoteViews.setTextViewText(R.id.emoji1, charSequence);
        remoteViews.setTextViewText(R.id.emoji2, charSequence);
        remoteViews.setTextViewText(R.id.emoji3, charSequence);
        remoteViews.setViewVisibility(R.id.emojis, 0);
    }

    private RemoteViews setLaunchIntents(RemoteViews remoteViews) {
        PeopleTileKey peopleTileKey = this.mKey;
        if (PeopleTileKey.isValid(peopleTileKey) && this.mTile != null) {
            try {
                Intent intent = new Intent(this.mContext, (Class<?>) LaunchConversationActivity.class);
                intent.addFlags(1350598656);
                intent.putExtra("extra_tile_id", peopleTileKey.getShortcutId());
                intent.putExtra("extra_package_name", peopleTileKey.getPackageName());
                intent.putExtra("extra_user_handle", new UserHandle(peopleTileKey.getUserId()));
                PeopleSpaceTile peopleSpaceTile = this.mTile;
                if (peopleSpaceTile != null) {
                    intent.putExtra("extra_notification_key", peopleSpaceTile.getNotificationKey());
                }
                remoteViews.setOnClickPendingIntent(android.R.id.background, PendingIntent.getActivity(this.mContext, this.mAppWidgetId, intent, 167772160));
                return remoteViews;
            } catch (Exception e) {
                PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("Failed to add launch intents: ", "PeopleTileView", e);
            }
        }
        return remoteViews;
    }

    private void setPredefinedIconVisible(RemoteViews remoteViews) throws Resources.NotFoundException {
        remoteViews.setViewVisibility(R.id.predefined_icon, 0);
        if (this.mLayoutSize == 1) {
            int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.before_predefined_icon_padding);
            boolean z = this.mIsLeftToRight;
            remoteViews.setViewPadding(R.id.name, z ? 0 : dimensionPixelSize, 0, z ? dimensionPixelSize : 0, 0);
        }
    }

    public static void setPunctuationBackground(RemoteViews remoteViews, CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            remoteViews.setViewVisibility(R.id.punctuations, 8);
            return;
        }
        remoteViews.setTextViewText(R.id.punctuation1, charSequence);
        remoteViews.setTextViewText(R.id.punctuation2, charSequence);
        remoteViews.setTextViewText(R.id.punctuation3, charSequence);
        remoteViews.setTextViewText(R.id.punctuation4, charSequence);
        remoteViews.setTextViewText(R.id.punctuation5, charSequence);
        remoteViews.setTextViewText(R.id.punctuation6, charSequence);
        remoteViews.setViewVisibility(R.id.punctuations, 0);
    }

    private RemoteViews setViewForContentLayout(RemoteViews remoteViews) {
        float f = this.mDensity;
        CharSequence doubleEmoji = getDoubleEmoji("");
        if (TextUtils.isEmpty(doubleEmoji)) {
            CharSequence doublePunctuation = getDoublePunctuation("");
            setEmojiBackground(remoteViews, null);
            setPunctuationBackground(remoteViews, doublePunctuation);
        } else {
            setEmojiBackground(remoteViews, doubleEmoji);
            setPunctuationBackground(remoteViews, null);
        }
        remoteViews.setContentDescription(R.id.predefined_icon, null);
        remoteViews.setContentDescription(R.id.text_content, null);
        remoteViews.setContentDescription(R.id.name, null);
        remoteViews.setContentDescription(R.id.image, null);
        remoteViews.setAccessibilityTraversalAfter(R.id.text_content, R.id.name);
        int i = this.mLayoutSize;
        if (i == 0) {
            remoteViews.setViewVisibility(R.id.predefined_icon, 0);
            remoteViews.setViewVisibility(R.id.name, 8);
        } else {
            remoteViews.setViewVisibility(R.id.predefined_icon, 8);
            remoteViews.setViewVisibility(R.id.name, 0);
            remoteViews.setViewVisibility(R.id.text_content, 0);
            remoteViews.setViewVisibility(R.id.subtext, 8);
            remoteViews.setViewVisibility(R.id.image, 8);
            remoteViews.setViewVisibility(R.id.scrim_layout, 8);
        }
        if (i == 1) {
            int iFloor = (int) Math.floor(16.0f * f);
            int iFloor2 = (int) Math.floor(this.mMediumVerticalPadding * f);
            remoteViews.setViewPadding(R.id.content, iFloor, iFloor2, iFloor, iFloor2);
            remoteViews.setViewPadding(R.id.name, 0, 0, 0, 0);
            if (this.mHeight > ((int) (this.mContext.getResources().getDimension(R.dimen.medium_height_for_max_name_text_size) / f))) {
                remoteViews.setTextViewTextSize(R.id.name, 0, (int) this.mContext.getResources().getDimension(R.dimen.max_name_text_size_for_medium));
            }
        }
        if (i == 2) {
            remoteViews.setViewPadding(R.id.name, 0, 0, 0, this.mContext.getResources().getDimensionPixelSize(R.dimen.below_name_text_padding));
            remoteViews.setInt(R.id.content, "setGravity", 48);
        }
        remoteViews.setViewLayoutHeightDimen(R.id.predefined_icon, R.dimen.regular_predefined_icon);
        remoteViews.setViewLayoutWidthDimen(R.id.predefined_icon, R.dimen.regular_predefined_icon);
        remoteViews.setViewVisibility(R.id.messages_count, 8);
        if (this.mTile.getUserName() != null) {
            remoteViews.setTextViewText(R.id.name, this.mTile.getUserName());
        }
        return remoteViews;
    }

    public final RemoteViewsAndSizes createDndRemoteViews() {
        StaticLayout staticLayoutBuild;
        int maxAvatarSize;
        int i = this.mWidth;
        int i2 = this.mHeight;
        float f = this.mDensity;
        RemoteViews remoteViews = new RemoteViews(this.mContext.getPackageName(), getViewForDndRemoteViews());
        int sizeInDp = getSizeInDp(R.dimen.avatar_size_for_medium_empty);
        int sizeInDp2 = getSizeInDp(R.dimen.max_people_avatar_size);
        String string = this.mContext.getString(R.string.paused_by_dnd);
        remoteViews.setTextViewText(R.id.text_content, string);
        int i3 = this.mLayoutSize;
        int i4 = i3 == 2 ? R.dimen.content_text_size_for_large : R.dimen.content_text_size_for_medium;
        remoteViews.setTextViewTextSize(R.id.text_content, 0, this.mContext.getResources().getDimension(i4));
        int lineHeightFromResource = getLineHeightFromResource(i4);
        if (i3 == 1) {
            remoteViews.setInt(R.id.text_content, "setMaxLines", (i2 - 16) / lineHeightFromResource);
        } else {
            int i5 = (int) (16.0f * f);
            int i6 = (int) (14.0f * f);
            int sizeInDp3 = getSizeInDp(i3 == 0 ? R.dimen.regular_predefined_icon : R.dimen.largest_predefined_icon);
            int i7 = (i2 - 32) - sizeInDp3;
            int i8 = i - 32;
            int sizeInDp4 = getSizeInDp(R.dimen.padding_between_suppressed_layout_items) * 2;
            int i9 = (i7 - sizeInDp) - sizeInDp4;
            try {
                TextView textView = new TextView(this.mContext);
                textView.setTextSize(0, this.mContext.getResources().getDimension(i4));
                textView.setTextAppearance(android.R.style.TextAppearance.DeviceDefault);
                staticLayoutBuild = StaticLayout.Builder.obtain(string, 0, string.length(), textView.getPaint(), (int) (i8 * f)).setBreakStrategy(0).build();
            } catch (Exception e) {
                PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("Could not create static layout: ", "PeopleTileView", e);
                staticLayoutBuild = null;
            }
            int height = staticLayoutBuild == null ? Integer.MAX_VALUE : (int) (staticLayoutBuild.getHeight() / f);
            if (height > i9 || i3 != 2) {
                if (i3 != 0) {
                    remoteViews = new RemoteViews(this.mContext.getPackageName(), R.layout.people_tile_small);
                }
                maxAvatarSize = getMaxAvatarSize(remoteViews);
                remoteViews.setViewVisibility(R.id.messages_count, 8);
                remoteViews.setViewVisibility(R.id.name, 8);
                remoteViews.setContentDescription(R.id.predefined_icon, string);
            } else {
                remoteViews.setViewVisibility(R.id.text_content, 0);
                remoteViews.setInt(R.id.text_content, "setMaxLines", i9 / lineHeightFromResource);
                remoteViews.setContentDescription(R.id.predefined_icon, null);
                maxAvatarSize = MathUtils.clamp(Math.min(i - 32, (i7 - height) - sizeInDp4), (int) (10.0f * f), sizeInDp2);
                remoteViews.setViewPadding(android.R.id.background, i5, i6, i5, i5);
                float f2 = sizeInDp3;
                remoteViews.setViewLayoutWidth(R.id.predefined_icon, f2, 1);
                remoteViews.setViewLayoutHeight(R.id.predefined_icon, f2, 1);
            }
            sizeInDp = maxAvatarSize;
            remoteViews.setViewVisibility(R.id.predefined_icon, 0);
            remoteViews.setImageViewResource(R.id.predefined_icon, R.drawable.ic_qs_dnd_on);
        }
        RemoteViewsAndSizes remoteViewsAndSizes = new RemoteViewsAndSizes();
        remoteViewsAndSizes.mRemoteViews = remoteViews;
        remoteViewsAndSizes.mAvatarSize = sizeInDp;
        VarHandle.storeStoreFence();
        return remoteViewsAndSizes;
    }

    public final RemoteViews createStatusRemoteViews(ConversationStatus conversationStatus) throws Resources.NotFoundException {
        int i;
        int i2 = this.mLayoutSize;
        RemoteViews viewForContentLayout = setViewForContentLayout(new RemoteViews(this.mContext.getPackageName(), getLayoutForContent()));
        CharSequence description = conversationStatus.getDescription();
        CharSequence string = "";
        if (TextUtils.isEmpty(description)) {
            switch (conversationStatus.getActivity()) {
                case 1:
                    description = this.mContext.getString(R.string.birthday_status);
                    break;
                case 2:
                    description = this.mContext.getString(R.string.anniversary_status);
                    break;
                case 3:
                    description = this.mContext.getString(R.string.new_story_status);
                    break;
                case 4:
                    description = this.mContext.getString(R.string.audio_status);
                    break;
                case 5:
                    description = this.mContext.getString(R.string.video_status);
                    break;
                case 6:
                    description = this.mContext.getString(R.string.game_status);
                    break;
                case 7:
                    description = this.mContext.getString(R.string.location_status);
                    break;
                case 8:
                    description = this.mContext.getString(R.string.upcoming_birthday_status);
                    break;
                default:
                    description = "";
                    break;
            }
        }
        setPredefinedIconVisible(viewForContentLayout);
        int i3 = R.id.text_content;
        viewForContentLayout.setTextViewText(R.id.text_content, description);
        if (conversationStatus.getActivity() == 1 || conversationStatus.getActivity() == 8) {
            Pattern pattern = EmojiHelper.EMOJI_PATTERN;
            setEmojiBackground(viewForContentLayout, "🎂");
        }
        Icon icon = conversationStatus.getIcon();
        if (icon != null) {
            viewForContentLayout.setViewVisibility(R.id.scrim_layout, 0);
            viewForContentLayout.setImageViewIcon(R.id.status_icon, icon);
            if (i2 == 2) {
                viewForContentLayout.setInt(R.id.content, "setGravity", 80);
                viewForContentLayout.setViewVisibility(R.id.name, 8);
                viewForContentLayout.setColorAttr(R.id.text_content, "setTextColor", android.R.attr.textColorPrimary);
            } else if (i2 == 1) {
                viewForContentLayout.setViewVisibility(R.id.text_content, 8);
                viewForContentLayout.setTextViewText(R.id.name, description);
            }
        } else {
            viewForContentLayout.setColorAttr(R.id.text_content, "setTextColor", android.R.attr.textColorSecondary);
            setMaxLines(viewForContentLayout, false);
        }
        setAvailabilityDotPadding(viewForContentLayout, R.dimen.availability_dot_status_padding);
        switch (conversationStatus.getActivity()) {
            case 1:
                i = R.drawable.ic_cake;
                break;
            case 2:
                i = R.drawable.ic_celebration;
                break;
            case 3:
                i = R.drawable.ic_pages;
                break;
            case 4:
                i = R.drawable.ic_music_note;
                break;
            case 5:
                i = R.drawable.ic_video;
                break;
            case 6:
                i = R.drawable.ic_play_games;
                break;
            case 7:
                i = R.drawable.ic_location;
                break;
            case 8:
                i = R.drawable.ic_gift;
                break;
            default:
                i = R.drawable.ic_person;
                break;
        }
        viewForContentLayout.setImageViewResource(R.id.predefined_icon, i);
        CharSequence userName = this.mTile.getUserName();
        if (TextUtils.isEmpty(conversationStatus.getDescription())) {
            switch (conversationStatus.getActivity()) {
                case 1:
                    string = this.mContext.getString(R.string.birthday_status_content_description, userName);
                    break;
                case 2:
                    string = this.mContext.getString(R.string.anniversary_status_content_description, userName);
                    break;
                case 3:
                    string = this.mContext.getString(R.string.new_story_status_content_description, userName);
                    break;
                case 4:
                    string = this.mContext.getString(R.string.audio_status);
                    break;
                case 5:
                    string = this.mContext.getString(R.string.video_status);
                    break;
                case 6:
                    string = this.mContext.getString(R.string.game_status);
                    break;
                case 7:
                    string = this.mContext.getString(R.string.location_status_content_description, userName);
                    break;
                case 8:
                    string = this.mContext.getString(R.string.upcoming_birthday_status_content_description, userName);
                    break;
            }
        } else {
            string = conversationStatus.getDescription();
        }
        String string2 = this.mContext.getString(R.string.new_status_content_description, this.mTile.getUserName(), string);
        if (i2 == 0) {
            viewForContentLayout.setContentDescription(R.id.predefined_icon, string2);
            return viewForContentLayout;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                return viewForContentLayout;
            }
            viewForContentLayout.setContentDescription(R.id.text_content, string2);
            return viewForContentLayout;
        }
        if (icon != null) {
            i3 = R.id.name;
        }
        viewForContentLayout.setContentDescription(i3, string2);
        return viewForContentLayout;
    }

    @VisibleForTesting
    public CharSequence getDoubleEmoji(CharSequence charSequence) {
        Matcher matcher = EmojiHelper.EMOJI_PATTERN.matcher(charSequence);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        while (matcher.find()) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            arrayList.add(new Pair(Integer.valueOf(iStart), Integer.valueOf(iEnd)));
            arrayList2.add(charSequence.subSequence(iStart, iEnd));
        }
        if (arrayList.size() < 2) {
            return null;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            int i2 = i - 1;
            if (Objects.equals(((Pair) arrayList.get(i)).first, ((Pair) arrayList.get(i2)).second) && Objects.equals(arrayList2.get(i), arrayList2.get(i2))) {
                return (CharSequence) arrayList2.get(i);
            }
        }
        return null;
    }

    @VisibleForTesting
    public CharSequence getDoublePunctuation(CharSequence charSequence) {
        if (!ANY_DOUBLE_MARK_PATTERN.matcher(charSequence).find()) {
            return null;
        }
        if (MIXED_MARK_PATTERN.matcher(charSequence).find()) {
            return "!?";
        }
        Matcher matcher = DOUBLE_QUESTION_PATTERN.matcher(charSequence);
        if (!matcher.find()) {
            return "!";
        }
        Matcher matcher2 = DOUBLE_EXCLAMATION_PATTERN.matcher(charSequence);
        return (matcher2.find() && matcher.start() >= matcher2.start()) ? "!" : "?";
    }

    public final int getLineHeightFromResource(int i) {
        try {
            TextView textView = new TextView(this.mContext);
            textView.setTextSize(0, this.mContext.getResources().getDimension(i));
            textView.setTextAppearance(android.R.style.TextAppearance.DeviceDefault);
            return (int) (textView.getLineHeight() / this.mDensity);
        } catch (Exception e) {
            Log.e("PeopleTileView", "Could not create text view: " + e);
            return this.getSizeInDp(R.dimen.content_text_size_for_medium);
        }
    }

    public final int getMaxAvatarSize(RemoteViews remoteViews) {
        int i = this.mWidth;
        int i2 = this.mHeight;
        int layoutId = remoteViews.getLayoutId();
        int sizeInDp = getSizeInDp(R.dimen.avatar_size_for_medium);
        if (layoutId == R.layout.people_tile_medium_empty) {
            return getSizeInDp(R.dimen.max_people_avatar_size_for_large_content);
        }
        if (layoutId == R.layout.people_tile_medium_with_content) {
            return getSizeInDp(R.dimen.avatar_size_for_medium);
        }
        if (layoutId == R.layout.people_tile_small) {
            sizeInDp = Math.min(i2 - (Math.max(18, getLineHeightFromResource(R.dimen.name_text_size_for_small)) + 18), i - 8);
        }
        if (layoutId == R.layout.people_tile_small_horizontal) {
            sizeInDp = Math.min(i2 - 10, i - 16);
        }
        if (layoutId == R.layout.people_tile_large_with_notification_content) {
            return Math.min(i2 - ((getLineHeightFromResource(R.dimen.content_text_size_for_large) * 3) + 62), getSizeInDp(R.dimen.max_people_avatar_size_for_large_content));
        }
        if (layoutId == R.layout.people_tile_large_with_status_content) {
            return Math.min(i2 - ((getLineHeightFromResource(R.dimen.content_text_size_for_large) * 3) + 76), getSizeInDp(R.dimen.max_people_avatar_size_for_large_content));
        }
        if (layoutId == R.layout.people_tile_large_empty) {
            sizeInDp = Math.min(i2 - ((getLineHeightFromResource(R.dimen.content_text_size_for_large) + (getLineHeightFromResource(R.dimen.name_text_size_for_large) + 28)) + 42), i - 28);
        }
        if (isDndBlockingTileData(this.mTile) && this.mLayoutSize != 0) {
            sizeInDp = createDndRemoteViews().mAvatarSize;
        }
        return Math.min(sizeInDp, getSizeInDp(R.dimen.max_people_avatar_size));
    }

    public final int getSizeInDp(int i) {
        Context context = this.mContext;
        return (int) (context.getResources().getDimension(i) / this.mDensity);
    }

    @VisibleForTesting
    public RemoteViews getViews() throws Resources.NotFoundException {
        int dimensionPixelSize;
        RemoteViews viewForTile = getViewForTile();
        int maxAvatarSize = getMaxAvatarSize(viewForTile);
        try {
            PeopleSpaceTile peopleSpaceTile = this.mTile;
            if (peopleSpaceTile != null) {
                if (peopleSpaceTile.getStatuses() == null || !this.mTile.getStatuses().stream().anyMatch(new PeopleTileViewHelper$$ExternalSyntheticLambda1(1))) {
                    viewForTile.setViewVisibility(R.id.availability, 8);
                    dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.availability_dot_missing_padding);
                } else {
                    viewForTile.setViewVisibility(R.id.availability, 0);
                    dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.availability_dot_shown_padding);
                    viewForTile.setContentDescription(R.id.availability, this.mContext.getString(R.string.person_available));
                }
                boolean z = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 0;
                viewForTile.setViewPadding(R.id.padding_before_availability, z ? dimensionPixelSize : 0, 0, z ? 0 : dimensionPixelSize, 0);
                PeopleSpaceTile peopleSpaceTile2 = this.mTile;
                boolean z2 = peopleSpaceTile2.getStatuses() != null && peopleSpaceTile2.getStatuses().stream().anyMatch(new PeopleTileViewHelper$$ExternalSyntheticLambda1(0));
                Context context = this.mContext;
                PeopleSpaceTile peopleSpaceTile3 = this.mTile;
                Icon userIcon = peopleSpaceTile3.getUserIcon();
                String packageName = peopleSpaceTile3.getPackageName();
                PeopleTileKey peopleTileKey = PeopleSpaceUtils.EMPTY_KEY;
                viewForTile.setImageViewBitmap(R.id.person_icon, getPersonIconBitmap(context, maxAvatarSize, z2, userIcon, packageName, peopleSpaceTile3.getUserHandle().getIdentifier(), peopleSpaceTile3.isImportantConversation(), isDndBlockingTileData(peopleSpaceTile3)));
                if (z2) {
                    viewForTile.setContentDescription(R.id.person_icon, this.mContext.getString(R.string.new_story_status_content_description, this.mTile.getUserName()));
                } else {
                    viewForTile.setContentDescription(R.id.person_icon, null);
                }
            }
        } catch (Exception e) {
            PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("Failed to set common fields: ", "PeopleTileView", e);
        }
        return setLaunchIntents(viewForTile);
    }

    public final void setAvailabilityDotPadding(RemoteViews remoteViews, int i) throws Resources.NotFoundException {
        int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(i);
        int dimensionPixelSize2 = this.mContext.getResources().getDimensionPixelSize(R.dimen.medium_content_padding_above_name);
        boolean z = this.mIsLeftToRight;
        remoteViews.setViewPadding(R.id.medium_content, z ? dimensionPixelSize : 0, 0, z ? 0 : dimensionPixelSize, dimensionPixelSize2);
    }

    public final void setMaxLines(RemoteViews remoteViews, boolean z) {
        int lineHeightFromResource;
        int i;
        int sizeInDp;
        int i2 = this.mLayoutSize;
        if (i2 == 2) {
            lineHeightFromResource = getLineHeightFromResource(R.dimen.name_text_size_for_large_content);
            i = R.dimen.content_text_size_for_large;
        } else {
            lineHeightFromResource = getLineHeightFromResource(R.dimen.name_text_size_for_medium_content);
            i = R.dimen.content_text_size_for_medium;
        }
        boolean z2 = remoteViews.getLayoutId() == R.layout.people_tile_large_with_status_content;
        int i3 = this.mHeight;
        if (i2 == 1) {
            sizeInDp = i3 - ((this.mMediumVerticalPadding * 2) + (lineHeightFromResource + 12));
        } else if (i2 != 2) {
            sizeInDp = -1;
        } else {
            sizeInDp = i3 - ((getSizeInDp(R.dimen.max_people_avatar_size_for_large_content) + lineHeightFromResource) + (z2 ? 76 : 62));
        }
        int iMax = Math.max(2, Math.floorDiv(sizeInDp, getLineHeightFromResource(i)));
        if (z) {
            iMax--;
        }
        remoteViews.setInt(R.id.text_content, "setMaxLines", iMax);
    }
}
