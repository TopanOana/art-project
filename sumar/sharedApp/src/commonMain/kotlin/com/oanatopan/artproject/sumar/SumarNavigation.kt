package com.oanatopan.artproject.sumar

import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.ui.NavDisplay

/**
 * Shows the top of [backStack], with the screens sliding sideways: a new one comes in from the
 * right, and going back brings the one before in from the left.
 *
 * SUMAR's own rather than `design:navigation`'s `RisoNavigation`, which had this slide until it
 * switched to a fade for the Riso print theme (merged 2026-12-24). SUMAR has no Riso theme, so
 * that fade wouldn't show here, and Oana prefers the slide.
 */
@Composable
internal fun <T : NavKey> SumarNavigation(
    backStack: NavBackStack<T>,
    modifier: Modifier = Modifier,
    entryProvider: (key: T) -> NavEntry<T>,
) {
    NavDisplay(
        backStack = backStack,
        modifier = modifier,
        entryProvider = entryProvider,
        transitionSpec = { forward },
        popTransitionSpec = { back },
        predictivePopTransitionSpec = { back },
    )
}

private val forward =
    slideInHorizontally(initialOffsetX = { it }) togetherWith slideOutHorizontally(targetOffsetX = { -it })

private val back =
    slideInHorizontally(initialOffsetX = { -it }) togetherWith slideOutHorizontally(targetOffsetX = { it })
