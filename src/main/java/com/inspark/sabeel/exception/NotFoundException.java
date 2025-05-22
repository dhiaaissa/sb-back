package com.inspark.sabeel.exception;

import java.io.Serial;

public class NotFoundException extends ApplicationException {

  @Serial private static final long serialVersionUID = 5477619054099558741L;

  public NotFoundException(NotFoundExceptionType type) {
    super(type);
  }

  public NotFoundException(NotFoundExceptionType type, Throwable cause) {
    super(type, cause);
  }

  public NotFoundException(NotFoundExceptionType type, String message, Throwable cause) {
    super(type, message, cause);
  }

  public NotFoundException(
      NotFoundExceptionType type, String message, Throwable cause, Object... keyParams) {
    super(type, message, cause, keyParams);
  }

  public NotFoundException(NotFoundExceptionType type, Object[] valueParams, Object... keyParams) {
    super(type, valueParams, keyParams);
  }

  public NotFoundException(NotFoundExceptionType type, Object... valueParams) {
    super(type, valueParams);
  }

  public enum NotFoundExceptionType implements ExceptionType {
    GENERIC(
        "error.server.not-found.generic.title",
        "error.server.not-found.generic.msg",
        "Resource not found 400"),

    USER_NOT_FOUND(
        "error.server.not-found.user.title",
        "error.server.not-found.user.msg",
        "User not found : {0}"),
    NOTIFICATION_NOT_FOUND(
        "error.server.not-found.notification.title",
        "error.server.not-found.notification.msg",
        "Notification not found : {0}"),

    CODE_NOT_FOUND(
        "error.server.not-found.code.title",
        "error.server.not-found.code.msg",
        "Code not found : {0}"),

    TOKEN_NOT_FOUND(
        "error.server.not-found.token.title",
        "error.server.not-found.token.msg",
        "Token not found : {0}"),
    PSYCHOLOGIST_NOT_FOUND(
        "error.server.not-found.psychologist.title",
        "error.server.not-found.psychologist.msg",
        "Psychologist not found : {0}"),

    ARTICLE_NOT_FOUND(
        "error.server.not-found.article.title",
        "error.server.not-found.article.msg",
        "Article not found : {0}"),
    EDUCATION_NOT_FOUND(
        "error.server.not-found.education.title",
        "error.server.not-found.education.msg",
        "Education not found : {0}"),
    TRAINING_NOT_FOUND(
        "error.server.not-found.training.title",
        "error.server.not-found.training.msg",
        "Training not found : {0}"),
    WORK_EXPERIENCE_NOT_FOUND(
        "error.server.not-found.work-experience.title",
        "error.server.not-found.work-experience.msg",
        "Work Experience not found : {0}"),
    USER_CONSTRAINT_NOT_FOUND(
        "error.server.not-found.user-constraint.title",
        "error.server.not-found.user-constraint.msg",
        "User Constraint not found : {0}"),
    QR_CODE_NOT_FOUND(
        "error.server.not-found.qr-code.title",
        "error.server.not-found.qr-code.msg",
        "QR Code not found : {0}"),
    SKILL_NOT_FOUND(
        "error.server.not-found.skill.title",
        "error.server.not-found.skill.msg",
        "Skill not found : {0}"),
    OPPORTUNITY_NOT_FOUND(
        "error.server.not-found.opportunity.title",
        "error.server.not-found.opportunity.msg",
        "Opportunity not found : {0}"),
    PARTNER_NOT_FOUND(
        "error.server.not-found.partner.title",
        "error.server.not-found.partner.msg",
        "Partner not found : {0}"),
    RESOURCE_NOT_FOUND(
        "error.server.not-found.resource.title",
        "error.server.not-found.resource.msg",
        "Resource not found : {0}"),
    JOB_OFFER_NOT_FOUND(
        "error.server.not-found.job-offer.title",
        "error.server.not-found.job-offer.msg",
        "Job Offer not found : {0}"),
    SURVEY_NOT_FOUND(
        "error.server.not-found.survey.title",
        "error.server.not-found.survey.msg",
        "Survey not found : {0}"),
    QUESTION_NOT_FOUND(
        "error.server.not-found.question.title",
        "error.server.not-found.question.msg",
        "Question not found : {0}"),
    OPTION_NOT_FOUND(
        "error.server.not-found.option.title",
        "error.server.not-found.option.msg",
        "Option not found : {0}"),
    INVALID_QUESTION_TYPE(
        "error.server.not-found.invalid-question-type.title",
        "error.server.not-found.invalid-question-type.msg",
        "Invalid question type : {0}"),
    INVALID_CATEGORY(
        "error.server.not-found.invalid-category.title",
        "error.server.not-found.invalid-category.msg",
        "Invalid category : {0}"),
    INVALID_TYPE(
        "error.server.not-found.invalid-type.title",
        "error.server.not-found.invalid-type.msg",
        "Invalid type : {0}"),
    FAVORITE_ITEM_NOT_FOUND(
        "error.server.not-found.favorite.title",
        "error.server.not-found.favorite.msg",
        "Favorite item not found : {0}"),
    POINTS_NOT_FOUND(
        "error.server.not-found.points.title",
        "error.server.not-found.points.msg",
        "Points not found : {0}"),
	  FINANCIAL_SUPPORT_NOT_FOUND(
		"error.server.not-found.financial-support.title",
		"error.server.not-found.financial-support.msg",
		"Financial Support not found : {0}"),
	  SOCIAL_SUPPORT_NOT_FOUND(
		"error.server.not-found.social-support.title",
		"error.server.not-found.social-support.msg",
		"Social Support not found : {0}"),
	  PSYCHOLOGICAL_SUPPORT_NOT_FOUND(
		"error.server.not-found.psychological-support.title",
		"error.server.not-found.psychological-support.msg",
		"Psychological Support not found : {0}"
	  ),
	  INSUFFICIENT_POINTS(
		"error.server.not-found.insufficient-points.title",
		"error.server.not-found.insufficient-points.msg",
		"Insufficient points : {0}"),
    NOT_AllOWED_TO_DELETE_FAVORITE(
        "error.server.not-found.not-allowed-to-delete-favorite.title",
        "error.server.not-found.not-allowed-to-delete-favorite.msg",
        "Not allowed to delete favorite : {0}"),
    INVALID_ITEM_ID(
        "error.server.not-found.invalid-item-id.title",
        "error.server.not-found.invalid-item-id.msg",
        "Invalid item id : {0}"),
    FAVORITE_ITEM_ALREADY_EXISTS(
        "error.server.not-found.favorite-item-already-exists.title",
        "error.server.not-found.favorite-item-already-exists.msg",
        "Favorite item already exists : {0}");

    private final String messageKey;
    private final String titleKey;
    private final String messageCause;

    NotFoundExceptionType(String titleKey, String messageKey, String messageCause) {
      this.messageKey = messageKey;
      this.titleKey = titleKey;
      this.messageCause = messageCause;
    }

    @Override
    public String getTitleKey() {
      return titleKey;
    }

    @Override
    public String getMessageKey() {
      return messageKey;
    }

    @Override
    public String getMessageCause() {
      return messageCause;
    }
  }
}
