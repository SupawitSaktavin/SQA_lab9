//นายศุภวิชญ์ ศักดิ์เทวินทร์ 663380239-8 Sec.1
package kku.sqa.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

import kku.sqa.api.MovieService;

class FavoriteMovieMockitoTest {

	@Test
	void testUsingMockito() {
		MovieService movieservice = mock(MovieService.class);
		List<String> movielist = Arrays.asList("Top Gun: Maverick action", "John Wick action", "Mission: Impossible action");
		
		when(movieservice.getMovieCatalogue("supawit", "action")).thenReturn(movielist);
		
		FavoriteMovie favoritemovie = new FavoriteMovie(movieservice);
		List<String> actionmovielist = favoritemovie.getMovie("supawit", "action");
		
		assertEquals(3, actionmovielist.size());		
	}

}
