package se331.backend.security.user;

/**
 * Defines the roles a user can have within the system, based on project requirements.
 */
public enum Role {
    READER, // Can view news and votes, can cast votes
    MEMBER, // Can do everything READER can, plus submit new news
    ADMIN   // Can do everything MEMBER can, plus manage users, news, and votes
}

